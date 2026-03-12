import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.ThreadModel;
import ex.*;

/**
 * ThreadListServlet
 *
 * スレッド一覧を表示するための Servlet
 * データベースからスレッド情報を取得し、
 * JSP に渡して表示する
 */
public class ThreadListServlet extends HttpServlet {
    /**
     * GETリクエスト処理
     *
     * スレッド一覧画面にアクセスされたときに呼び出される
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        RequestDispatcher rd = null;

        try {
            // ThreadQuery クラスを使ってスレッド一覧を取得
            // 検索窓にキーワードがある場合はタイトル検索でヒットしたスレッド一覧を表示
            // ない場合はスレッド一覧を全件表示

            // Get keyword from request
            String keyword = req.getParameter("keyword");

            List<ThreadModel> list;

            // If keyword exists → search
            if (keyword != null && !keyword.trim().isEmpty()) {
                list = ThreadQuery.searchByTitle(keyword.trim());
            } else {
                // Normal list
                list = ThreadQuery.getThreadList();
            }

            // JSP で使用するため、スレッド一覧をリクエストスコープに保存
            req.setAttribute("threadList", list);

            // スレッド一覧表示用 JSP へフォワード
            rd = req.getRequestDispatcher("threadlistj");
            rd.forward(req, res);

        } catch (DBException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}
