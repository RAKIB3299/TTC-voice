import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ex.*;
import model.ThreadModel;
import util.CookieUtil;

public class ThreadDeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            req.setCharacterEncoding("UTF-8");

            // リクエストパラメータからスレッドIDを取得、IDが不正な場合は例外を投げる
            String thIdStr = req.getParameter("threadId");
            if (thIdStr == null) {
                throw new NoContentException("スレッドIDが指定されていません。", null);
            }
            int thId = Integer.parseInt(thIdStr);

            // Cookie の user_id を取得
            String userId = CookieUtil.getOrCreateUserId(req, res);

            // ThreadCommandオブジェクト作成
            ThreadCommand cmd = new ThreadCommand();

            // DBからのDELETEを行う
            cmd.deleteThread(thId, userId);

            // 一覧へ戻る
            res.sendRedirect("threadlist");

        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}