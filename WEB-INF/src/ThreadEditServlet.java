import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import ex.*;
import model.ThreadModel;
import util.CookieUtil;

public class ThreadEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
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

            // スレッドIDに対応するスレッド情報を取得して本人チェックなどを行うメソッド呼び出し
            ThreadModel thread = cmd.getEditableThread(thId, userId);

            // スレッド情報をJSPに渡して表示
            req.setAttribute("thread", thread);
            RequestDispatcher dispatcher = req.getRequestDispatcher("threadeditj");
            dispatcher.forward(req, res);

        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}