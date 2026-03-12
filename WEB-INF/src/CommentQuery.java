// SQL・DB接続で使用するクラスをインポート
import util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// List・ArrayList を使うためのインポート
import java.util.ArrayList;
import java.util.List;

// コメント情報を保持するモデルクラス
import model.CommentModel;

// 独自例外のクラス
import ex.*;

/**
 * CommentQuery
 *
 * comments テーブルから
 * 指定されたスレッドIDに紐づくコメント一覧を取得するDAOクラス
 */
public class CommentQuery {
    /**
     * コメント全件取得用SQL
     *
     * 指定された th_id に対応するコメント全件を
     * 投稿日時の古い順（昇順）で取得する
     */
    private static final String SQL =
        "SELECT cm_id, cm_uid, cm_uname, cm_talk, cm_date " +
        "FROM comments " +
        "WHERE th_id = ? " +
        "ORDER BY cm_date ASC";

    /**
     * コメント１件取得用SQL
     * 指定された cm_id のスレッドを１件だけ取得する
     */
    public static final String SELECT_ONE_COMMENT =
        "SELECT cm_id, th_id, cm_uid, cm_uname, cm_talk, cm_date " +
        "FROM comments " +
        "WHERE cm_id = ? ";

    /**
     * コメント全件取得メソッド
     *
     * @param threadId スレッドID
     * @return 指定されたスレッドに紐づくコメント一覧（全件）
     */
    public static List<CommentModel> getCommentList(int threadId) throws DBException {
     
        // コメント情報を格納するリスト
        List<CommentModel> list = new ArrayList<>();
        
        // DB接続・SQL実行で使用するオブジェクト
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = DBUtil.getConnection();
            
            // プレースホルダ付きSQLを準備
            ps = conn.prepareStatement(SQL);
            
            // プレースホルダにスレッドIDをセット
            ps.setInt(1, threadId);
            
            // SQLを実行し、結果を取得
            rs = ps.executeQuery();
            
            // 取得したレコードを1件ずつ処理
            while (rs.next()) {
                // コメントモデルを生成
                CommentModel c = new CommentModel();

                // 各カラムの値をモデルにセット
                c.setId(rs.getInt("cm_id"));
                c.setUid(rs.getString("cm_uid"));
                c.setTalk(rs.getString("cm_talk"));
                c.setDate(rs.getTimestamp("cm_date"));

                // ユーザー名だけは、NULLだった場合の規定値あり
                String uname = rs.getString("cm_uname");
                if (uname == null) {
                    uname = "名無しボイス";
                }
                c.setUname(uname);

                // コメントをリストに追加
                list.add(c);
            }

        // 例外発生時はDBExceptionを投げる
        } catch (SQLException e) {
            throw new DBException("コメント一覧取得中にDBエラーが発生しました。", e);

        } finally {
            try {
                // 使用したリソースをクローズ
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
            }
        }

        // コメント一覧を返す
        return list;
    }

    /**
     * コメント１件取得メソッド
     *
     * @return コメント情報
     */
    public static CommentModel getCommentById(int commentId) throws DBException {
     
        // コメント情報を格納するリスト
        CommentModel comment = null;
        
        // DB接続・SQL実行で使用するオブジェクト
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = DBUtil.getConnection();
            
            // プレースホルダ付きSQLを準備
            ps = conn.prepareStatement(SELECT_ONE_COMMENT);
            
            // プレースホルダにスレッドIDをセット
            ps.setInt(1, commentId);
            
            // SQLを実行し、結果を取得
            rs = ps.executeQuery();
            
            // データが存在する場合のみ取得
            if (rs.next()) {
                // コメントモデルを生成
                comment = new CommentModel();

                // 各カラムの値をモデルにセット
                comment.setId(rs.getInt("cm_id"));
                comment.setThId(rs.getInt("th_id"));
                comment.setUid(rs.getString("cm_uid"));
                comment.setTalk(rs.getString("cm_talk"));
                comment.setDate(rs.getTimestamp("cm_date"));

                // ユーザー名だけは、NULLだった場合の規定値あり
                String uname = rs.getString("cm_uname");
                if (uname == null) {
                    uname = "名無しボイス";
                }
                comment.setUname(uname);
            }

        // 例外発生時はDBExceptionを投げる
        } catch (SQLException e) {
            throw new DBException("コメント取得中にDBエラーが発生しました。", e);

        } finally {
            try {
                // 使用したリソースをクローズ
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
            }
        }

        // コメント情報を返す
        return comment;
    }
}