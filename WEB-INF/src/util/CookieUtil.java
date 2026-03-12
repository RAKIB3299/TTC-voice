package util;

import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Cookie;


public class CookieUtil {
    public static String getOrCreateUserId(HttpServletRequest req, HttpServletResponse res) {
        
        // 既存クッキー確認
        // ブラウザに「user_id」というクッキーがあるか調べる
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("user_id".equals(c.getName())) {
                    return c.getValue();                // 既存クッキーが返る
                }
            }
        }

        // 既存クッキーがない場合は新規生成
        String uuid = UUID.randomUUID().toString();     // randomUUIDメソッドで重複しない一意の値（UUID）を取得
        Cookie cookie = new Cookie("user_id", uuid);    // クッキーに保存
        cookie.setMaxAge(60 * 60 * 24 * 30);            // 30日間保存される
        res.addCookie(cookie);
        return uuid;                                    // 新規作成したクッキーが返る
    }
}