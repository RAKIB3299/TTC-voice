import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import ex.*;
import model.CommentModel;
import util.CookieUtil;

public class CommentUpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            req.setCharacterEncoding("UTF-8");

            // パラメータ取得
            int cmId = Integer.parseInt(req.getParameter("cmId"));
            String uname = req.getParameter("uname");
            String talk = req.getParameter("talk");

            // Cookie の user_id を取得
            String userId = CookieUtil.getOrCreateUserId(req, res);

            // CommentCommandオブジェクトのupdateCommentメソッドで
            // エラーチェックとDBのUPDATEを行う（戻り値としてスレッドIDも取得）
            CommentCommand cmd = new CommentCommand();
            int threadId = cmd.updateComment(cmId, userId, uname, talk);

            // 一覧へ
            res.sendRedirect("commentlist?threadId=" + threadId);

        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}