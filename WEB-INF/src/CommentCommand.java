import util.DBUtil;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ex.*;
import model.CommentModel;

public class CommentCommand {

    public void createCommand(String threadId, String uid, String uname, String talk) throws AppException {
        
        // IDは NOT NULL なので
        // 入力内容がnullもしくは空文字（もしくは空白のみ）なら例外
        if (threadId == null || threadId.trim().isEmpty()) {
            throw new NoContentException("IDが不正です。", null);
        }

        int id;

        try {
            id = Integer.parseInt(threadId.trim());
        } catch (NumberFormatException e) {
           throw new LogicException("IDが数字ではありません。", null);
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

        // コメントは NOT NULL なので
        // 入力内容がNULLもしくは空文字(もしくは空白のみ) なら例外
        if (talk == null || talk.trim().isEmpty()) {
            throw new NoContentException("コメントを入力してください", null);

         // 500文字を超えていたら例外
        } else if (talk.length() > 500) {
            throw new OverContentException("コメントは500文字以内にしてください。", null);
        }
        // トリムしてtalkに設定
        talk = talk.trim();
        
        // DB処理
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = DBUtil.getConnection();

            //SQL文を変数に格納する
            String sql =
            "INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk) " +
            "VALUES (?, ?, ?, ?)";
            
            //SQL文を元にDBに送る命令（PreparedStatement）を作成
            ps = cn.prepareStatement(sql);

            // １つ目のパラメータにIDをセット
            ps.setInt(1, id);

            // ２つ目のパラメータにuidをセット
            ps.setString(2, uid);

            // ３つ目のパラメータにユーザー名をセット
            // unameがnullの場合はSQLのNULLをセット
            if (uname == null) {
                ps.setNull(3, java.sql.Types.VARCHAR);
            } else {
                ps.setString(3, uname);
            }

            // ４つ目のパラメータにコメントをセット
            ps.setString(4, talk);

            //SQLを実行する
            ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new DBException("コメント投稿中にDBエラーが発生しました。", e);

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

    // 2026.2.20 getEditableCommentメソッド追加
    public CommentModel getEditableComment(int cmId, String userId) throws AppException {

        // userId 必須
        if (userId == null || userId.trim().isEmpty()) {
            throw new NoContentException("ユーザーIDが不正です。", null);
        }

        // コメント1件取得
        CommentModel comment = CommentQuery.getCommentById(cmId);
        if (comment == null) {
            throw new NoContentException("指定されたコメントは存在しません。", null);
        }

        // 本人チェック
        if (!userId.equals(comment.getUid())) {
            throw new LogicException("このコメントを編集できるのは投稿者本人のみです。", null);
        }

        return comment;
    }

    // 2026.2.20 updateCommentメソッド追加
    public int updateComment(int cmId, String userId, String uname, String talk) throws AppException {

        // userId 必須
        if (userId == null || userId.trim().isEmpty()) {
            throw new NoContentException("ユーザーIDが不正です。", null);
        }

        // コメント1件取得
        CommentModel comment = CommentQuery.getCommentById(cmId);
        if (comment == null) {
            throw new NoContentException("指定されたコメントは存在しません。", null);
        }

        // 本人チェック
        if (!userId.equals(comment.getUid())) {
            throw new LogicException("このコメントを編集できるのは投稿者本人のみです。", null);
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

        // コメントは NOT NULL なので
        // 入力内容がNULLもしくは空文字(もしくは空白のみ) なら例外
        if (talk == null || talk.trim().isEmpty()) {
            throw new NoContentException("コメントを入力してください", null);

         // 500文字を超えていたら例外
        } else if (talk.length() > 500) {
            throw new OverContentException("コメントは500文字以内にしてください。", null);
        }
        // トリムしてtalkに設定
        talk = talk.trim();

        // DB処理
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = DBUtil.getConnection();

            String sql =
                "UPDATE comments " +
                "SET cm_uname = ?, cm_talk = ? " +
                "WHERE cm_id = ?";

            ps = cn.prepareStatement(sql);

             // 1. ユーザー名
            if (uname == null) {
                ps.setNull(1, java.sql.Types.VARCHAR);
            } else {
                ps.setString(1, uname);
            }
 
            // 2. コメント
            ps.setString(2, talk);

            // 3. コメントID
            ps.setInt(3, cmId);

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

        return comment.getThId();
    }

    public int deleteComment(int cmId, String userId) throws AppException {

        // userId must exist
        if (userId == null || userId.trim().isEmpty()) {
            throw new NoContentException("ユーザーIDが不正です。", null);
        }

        // コメント1件取得
        CommentModel cm = CommentQuery.getCommentById(cmId);

        if (cm == null) {
            throw new NoContentException("コメントが存在しません。", null);
        }

        // 本人チェック
        if (!userId.equals(cm.getUid())) {
            throw new LogicException("このコメントを削除できるのは投稿者本人のみです。", null);
        }

        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = DBUtil.getConnection();

            String sql = "DELETE FROM comments WHERE cm_id = ?";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, cmId);

            int result = ps.executeUpdate();

        } catch (SQLException e) {
            throw new DBException("コメント削除中にDBエラーが発生しました。", e);

        } finally {
            try {
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (SQLException e) {}
        }

        // サーブレットが戻り先に使うためthreadIdを返す
        return cm.getThId();
    }

}