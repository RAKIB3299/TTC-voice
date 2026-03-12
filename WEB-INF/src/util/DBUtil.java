package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBUtil
 *
 * データベース接続を管理するユーティリティクラス
 * 全DAOクラスはこのクラスを通して接続を取得する
 */
public class DBUtil {

    // ===== データベース接続情報 =====
    private static final String URL =
        "jdbc:oracle:thin:@localhost:1521:orcl";

    private static final String USER = "bbs_user";
    private static final String PASS = "orcl";

    // ===== Oracle Driver を1回だけロード =====
    static {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Oracle JDBC Driver not found.", e);
        }
    }

    /**
     * データベース接続を取得する
     *
     * @return Connection
     * @throws SQLException
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}