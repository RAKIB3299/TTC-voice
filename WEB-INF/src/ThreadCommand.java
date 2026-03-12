import util.DBUtil;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ex.*;
import model.ThreadModel;

public class ThreadCommand {

    public void createThread(String title, String uid, String uname, String description) throws AppException {
        
        // タイトルは NOT NULL なので
        // 入力内容がnullもしくは空文字（もしくは空白のみ）なら例外
        if (title == null || title.trim().isEmpty()) {
            throw new NoContentException("タイトルを入力してください。", null);
        }
        // トリムしてtitleに設定
        title = title.trim();

        // タイトルが100文字を超えていたら例外
        if (title.length() > 100) {
            throw new OverContentException("タイトルは100文字以内にしてください。", null);
        }

        // ユーザー名は NULL OK（名無し）
        // NULLではない場合
        if (uname != null) {
            // トリムしてunameに設定
            uname = uname.trim();

            // ただし空白だけだった時はnullを設定
            if (uname.isEmpty()) {
                uname = null;

            // 30文字を超えていたら例外
            } else if (uname.length() > 30) {
                throw new OverContentException("ユーザー名は30文字以内にしてください。", null);
            }
        }

        // 説明文は NULL OK
        // NULLではない場合
        if (description != null) {
            // トリムしてdescriptionに設定
            description = description.trim();

            // ただし空白だけだった時はnullを設定
            if (description.isEmpty()) {
                description = null;

            // 500文字を超えていたら例外
            } else if (description.length() > 500) {
                throw new OverContentException("説明文は500文字以内にしてください。", null);
            }
        }
        
        // DB処理
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = DBUtil.getConnection();

            //SQL文を変数に格納する
            String sql =
            "INSERT INTO threads (th_title, th_description, th_uid, th_uname) " +
            "VALUES (?, ?, ?, ?)";
            
            //SQL文を元にDBに送る命令（PreparedStatement）を作成
            ps = cn.prepareStatement(sql);

            // １つ目のパラメータにタイトルをセット
            ps.setString(1, title);

            // ２つ目のパラメータに説明文をセット
            // descriptionがnullの場合はSQLのNULLをセット
            if (description == null) {
                ps.setNull(2, java.sql.Types.VARCHAR);
            } else {
                ps.setString(2, description);
            }

            // ３つ目のパラメータにユーザーIDをセット
            ps.setString(3, uid);

            // ４つ目のパラメータにユーザー名をセット
            // unameがnullの場合はSQLのNULLをセット
            if (uname == null) {
                ps.setNull(4, java.sql.Types.VARCHAR);
            } else {
                ps.setString(4, uname);
            }

            //SQLを実行する
            ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new DBException("スレッド作成中にDBエラーが発生しました。", e);

        } finally {
            try {
                //ステートメントをクローズする
                if (ps != null) ps.close();

                //RDBMSから切断する
                if (cn != null) cn.close();
            } catch (SQLException e) {
            }
        }
    }

    // 2026.2.20 getEditableThreadメソッド追加
    public ThreadModel getEditableThread(int thId, String userId) throws AppException {

        // userId 必須
        if (userId == null || userId.trim().isEmpty()) {
            throw new NoContentException("ユーザーIDが不正です。", null);
        }

        // スレッド1件取得
        ThreadModel thread = ThreadQuery.getThreadById(thId);
        if (thread == null) {
            throw new NoContentException("指定されたスレッドは存在しません。", null);
        }

        // 本人チェック
        if (!userId.equals(thread.getUid())) {
            throw new LogicException("このスレッドを編集できるのは投稿者本人のみです。", null);
        }

        return thread;
    }

    // 2026.2.18 updateThreadメソッド追加
    public void updateThread(int thId, String title, String userId, String uname, String description) throws AppException {

        // userId 必須
        if (userId == null || userId.trim().isEmpty()) {
            throw new NoContentException("ユーザーIDが不正です。", null);
        }

        // スレッド1件取得
        ThreadModel thread = ThreadQuery.getThreadById(thId);
        if (thread == null) {
            throw new NoContentException("指定されたスレッドは存在しません。", null);
        }

        // 本人チェック
        if (!userId.equals(thread.getUid())) {
            throw new LogicException("このスレッドを編集できるのは投稿者本人のみです。", null);
        }

        // タイトル必須
        if (title == null || title.trim().isEmpty()) {
            throw new NoContentException("タイトルを入力してください。", null);
        }
        title = title.trim();

        // タイトル100文字以内
        if (title.length() > 100) {
            throw new OverContentException("タイトルは100文字以内にしてください。", null);
        }

        // ユーザー名（NULL OK）
        if (uname != null) {
            uname = uname.trim();
            if (uname.isEmpty()) {
                uname = null;
            } else if (uname.length() > 30) {
                throw new OverContentException("ユーザー名は30文字以内にしてください。", null);
            }
        }

        // 説明文（NULL OK）
        if (description != null) {
            description = description.trim();
            if (description.isEmpty()) {
                description = null;
            } else if (description.length() > 500) {
                throw new OverContentException("説明文は500文字以内にしてください。", null);
            }
        }

        // DB処理
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = DBUtil.getConnection();

            String sql =
                "UPDATE threads " +
                "SET th_title = ?, th_description = ?, th_uname = ? " +
                "WHERE th_id = ?";

            ps = cn.prepareStatement(sql);

            // 1. タイトル
            ps.setString(1, title);

            // 2. 説明文
            if (description == null) {
                ps.setNull(2, java.sql.Types.VARCHAR);
            } else {
                ps.setString(2, description);
            }

            // 3. ユーザー名
            if (uname == null) {
                ps.setNull(3, java.sql.Types.VARCHAR);
            } else {
                ps.setString(3, uname);
            }

            // 4. スレッドID
            ps.setInt(4, thId);

            //SQLを実行する
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DBException("スレッド更新中にDBエラーが発生しました。", e);

        } finally {
            try {
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (SQLException e) {}
        }
    }

    // 2026.2.18 deleteThreadメソッド追加
    public void deleteThread(int thId, String userId) throws AppException {

        // userId 必須
        if (userId == null || userId.trim().isEmpty()) {
            throw new NoContentException("ユーザーIDが不正です。", null);
        }

        // スレッド1件取得
        ThreadModel thread = ThreadQuery.getThreadById(thId);
        if (thread == null) {
            throw new NoContentException("指定されたスレッドは存在しません。", null);
        }

        // 本人チェック
        if (!userId.equals(thread.getUid())) {
            throw new LogicException("このスレッドを削除できるのは投稿者本人のみです。", null);
        }

        // DELETE処理
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = DBUtil.getConnection();

            //SQL文を変数に格納する
            String sql =
                "DELETE FROM threads " +
                "WHERE th_id = ?";

            ps = cn.prepareStatement(sql);

            // 1. スレッドID
            ps.setInt(1, thId);

            //SQLを実行する
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DBException("スレッド更新中にDBエラーが発生しました。", e);

        } finally {
            try {
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (SQLException e) {}
        }
    }
}