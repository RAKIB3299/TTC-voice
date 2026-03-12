// SQL・DB接続で使用するクラスをインポート
import util.DBUtil;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// List・ArrayList を使うためのインポート
import java.util.ArrayList;
import java.util.List;

// スレッド情報を保持するモデルクラス
import model.ThreadModel;

// 独自例外のクラス
import ex.*;

/**
 * ThreadQuery
 * 
 * threads テーブルに対して
 * ・スレッド全件取得
 * ・スレッド１件取得
 * ・タイトル検索
 * を行うDAOクラス
 */
public class ThreadQuery {
    /**
     * スレッド全件取得用SQL
     * 各スレッドに対して、コメント数(cmCount)も取得する
     * 日付の新しい順で並び替える
     */
    public static final String SELECT_ALL_THREAD =
        "SELECT th_id, th_title, th_description, th_uid, th_uname, th_date, " +
        "       (SELECT COUNT(*) FROM comments WHERE th_id = threads.th_id) AS cmCount " +
        "FROM threads " +
        "ORDER BY th_date DESC";

    /**
     * スレッド１件取得用SQL
     * 指定された th_id のスレッドを１件だけ取得する
     */
    public static final String SELECT_ONE_THREAD =
        "SELECT th_id, th_title, th_description, th_uid, th_uname, th_date, " +
        "       (SELECT COUNT(*) FROM comments WHERE th_id = threads.th_id) AS cmCount " +
        "FROM threads " +
        "WHERE th_id = ?";

    /**
     * スレッド全件取得メソッド
     * 
     * @return スレッド情報のリスト
     */
    public static List<ThreadModel> getThreadList() throws DBException {

        // スレッド情報を格納するリスト
        List<ThreadModel> threadList = new ArrayList<>();

        // DB接続・SQL実行で使用するオブジェクト
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();

            // SQL実行用のStatementを作成
            stmt = conn.createStatement();

            // 全件取得SQLを実行
            rs = stmt.executeQuery(SELECT_ALL_THREAD);

            // 取得したレコードを1件ずつ処理
            while (rs.next()) {

                // スレッドモデルを生成
                ThreadModel thread = new ThreadModel();

                // 各カラムの値をモデルにセット
                thread.setId(rs.getString("th_id"));
                thread.setTitle(rs.getString("th_title"));
                thread.setDescription(rs.getString("th_description"));
                thread.setUid(rs.getString("th_uid"));
                thread.setDate(rs.getTimestamp("th_date")); 
                
                // ユーザー名だけは、NULLだった場合の規定値あり
                String uname = rs.getString("th_uname");
                if (uname == null) {
                    uname = "名無しボイス";
                }
                thread.setUname(uname);

                // コメント数をセット
                thread.setCmCount(rs.getInt("cmCount"));

                // リストに追加
                threadList.add(thread);
            }

        // 例外発生時はDBExceptionを投げる
        } catch (SQLException e) {
            throw new DBException("スレッド一覧取得中にDBエラーが発生しました。", e);

        } finally {
            try {
                //リザルトセット・ステートメントをクローズする
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();

                //RDBMSから切断する
                if (conn != null) conn.close();
            } catch (SQLException e) {
            }
        }

        // スレッド一覧を返す
        return threadList;
    }

    /**
     * スレッド１件取得メソッド
     * 
     * @param thId スレッドID
     * @return スレッド情報（存在しない場合は null）
     */
    public static ThreadModel getThreadById(int thId) throws DBException {

        // 取得したスレッド情報を格納する変数
        ThreadModel thread = null;

        // DB接続・SQL実行で使用するオブジェクト
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();

            // プレースホルダ付きSQLを準備
            ps = conn.prepareStatement(SELECT_ONE_THREAD);

            // プレースホルダにスレッドIDをセット
            ps.setInt(1, thId);

            // SQLを実行
            rs = ps.executeQuery();

            // データが存在する場合のみ取得
            if (rs.next()) {
                // スレッドモデルを生成
                thread = new ThreadModel();

                // 各カラムの値をモデルにセット
                thread.setId(rs.getString("th_id"));
                thread.setTitle(rs.getString("th_title"));
                thread.setDescription(rs.getString("th_description"));
                thread.setUid(rs.getString("th_uid"));
                thread.setDate(rs.getTimestamp("th_date")); 

                // ユーザー名だけは、NULLだった場合の規定値あり
                String uname = rs.getString("th_uname");
                if (uname == null) {
                    uname = "名無しボイス";
                }
                thread.setUname(uname);

                // コメント数をセット
                thread.setCmCount(rs.getInt("cmCount"));
            }

        // 例外発生時はDBExceptionを投げる
        } catch (SQLException e) {
            throw new DBException("スレッド取得中にDBエラーが発生しました。", e);

        } finally {
            try {
                //リザルトセット・ステートメントをクローズする
                if (rs != null) rs.close();
                if (ps != null) ps.close();

                //RDBMSから切断する
                if (conn != null) conn.close();
            } catch (SQLException e) {
            }
        }
        // スレッド情報を返す（なければ null）
        return thread;
    }
    /**
    * タイトル検索メソッド
    */
    public static List<ThreadModel> searchByTitle(String keyword) throws DBException {

        List<ThreadModel> threadList = new ArrayList<>();

        String sql =
            "SELECT th_id, th_title, th_description, th_uid, th_uname, th_date, " +
            "       (SELECT COUNT(*) FROM comments WHERE th_id = threads.th_id) AS cmCount " +
            "FROM threads " +
            "WHERE th_title LIKE ? " +
            "ORDER BY th_date DESC";

        try (
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ThreadModel thread = new ThreadModel();

                    thread.setId(rs.getString("th_id"));
                    thread.setTitle(rs.getString("th_title"));
                    thread.setDescription(rs.getString("th_description"));
                    thread.setUid(rs.getString("th_uid"));
                    thread.setDate(rs.getTimestamp("th_date"));

                    String uname = rs.getString("th_uname");
                    if (uname == null) {
                        uname = "名無しボイス";
                    }
                    thread.setUname(uname);

                    thread.setCmCount(rs.getInt("cmCount"));

                    threadList.add(thread);
                }
            }
        } catch (SQLException e) {
            throw new DBException("検索に失敗しました。", e);
        }
        return threadList;
    }
}