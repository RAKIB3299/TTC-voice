import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import ex.*;
import model.ThreadModel;
import util.CookieUtil;

public class ThreadUpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            req.setCharacterEncoding("UTF-8");

            // パラメータ取得
            int thId = Integer.parseInt(req.getParameter("thId"));
            String title = req.getParameter("title");
            String uname = req.getParameter("uname");
            String description = req.getParameter("description");

            // Cookie の user_id を取得
            String userId = CookieUtil.getOrCreateUserId(req, res);

            // ThreadCommandオブジェクトのupdateThreadメソッドで
            // エラーチェックとDBのUPDATEを行う
            ThreadCommand cmd = new ThreadCommand();
            cmd.updateThread(thId, title, userId, uname, description);

            // 一覧へ
            res.sendRedirect("threadlist");

        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}