import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ex.*;
import util.CookieUtil;

public class CommentDeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            req.setCharacterEncoding("UTF-8");

            // リクエストパラメータからコメントIDを取得、IDが不正な場合は例外を投げる
            String cmIdStr = req.getParameter("commentId");
            if (cmIdStr == null) {
                throw new NoContentException("コメントIDが指定されていません。", null);
            }
            int cmId = Integer.parseInt(cmIdStr);

            // Cookie の user_id を取得
            String userId = CookieUtil.getOrCreateUserId(req, res);

            // CommentCommandオブジェクト作成
            CommentCommand cmd = new CommentCommand();

            // DBからのDELETEを行い、スレッドIDも取得
            int thId = cmd.deleteComment(cmId, userId);

            // 一覧へ戻る
            res.sendRedirect("commentlist?threadId=" + thId);

        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}
