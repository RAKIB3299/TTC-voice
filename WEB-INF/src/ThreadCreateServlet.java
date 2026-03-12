import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ex.*;
import util.CookieUtil;

public class ThreadCreateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // リクエストの文字コードを指定する
        req.setCharacterEncoding("UTF-8");

        // リクエストのパラメータを取得する
        String title = req.getParameter("title");
        String uname = req.getParameter("uname");
        String description = req.getParameter("description");

        // "user_id" のクッキーを取得する
        String uid = CookieUtil.getOrCreateUserId(req, res);

        try {
            // ThreadCommandオブジェクトを作成
            ThreadCommand cmd = new ThreadCommand();

            // ThreadCommandオブジェクトのcreateThreadメソッドで
            // エラーチェックとDBへのINSERTを行う
            cmd.createThread(title, uid, uname, description);

            // 一覧へ
            res.sendRedirect("threadlist");
        
        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}