import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import ex.*;
import model.CommentModel;
import util.CookieUtil;

public class CommentEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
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

            // コメントIDに対応するコメント情報を取得して本人チェックなどを行うメソッド呼び出し
            CommentModel comment = cmd.getEditableComment(cmId, userId);

            // コメント情報をJSPに渡して表示
            req.setAttribute("comment", comment);
            RequestDispatcher dispatcher = req.getRequestDispatcher("commenteditj");
            dispatcher.forward(req, res);

        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}