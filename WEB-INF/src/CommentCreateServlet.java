import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ex.*;
import util.CookieUtil;

public class CommentCreateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // リクエストの文字コードを指定する
        req.setCharacterEncoding("UTF-8");

        // リクエストのパラメータを取得する
        String threadId = req.getParameter("threadId");
        String uname = req.getParameter("uname");
        String talk = req.getParameter("talk");

        // "user_id" のクッキーを取得する
        String uid = CookieUtil.getOrCreateUserId(req, res);

        try {
            // CommentCommandオブジェクトを作成
            CommentCommand cmd = new CommentCommand();

            // DBへのINSERTを行う
            cmd.createCommand(threadId, uid, uname, talk);

            // 一覧へ
            res.sendRedirect("commentlist?threadId=" + threadId);
        
        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}