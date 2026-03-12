import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.CommentModel;
import model.ThreadModel;
import ex.*;

/**
 * CommentListServlet
 * 
 * 指定されたスレッドIDに紐づく
 * ・スレッド情報
 * ・コメント一覧
 * を取得し、コメント一覧画面へ遷移するServlet
 */

public class CommentListServlet extends HttpServlet {
    /**
     * GETリクエスト処理
     * 
     * スレッド一覧画面などから渡された threadId をもとに
     * 対象スレッドとコメント一覧を取得する
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        RequestDispatcher rd = null;

        try {

            // リクエストパラメータからスレッドIDを取得、IDが不正な場合は例外を投げる
            int thId;
            try {
                thId = Integer.parseInt(req.getParameter("threadId"));
            } catch (NumberFormatException e) {
                throw new LogicException("スレッドIDが不正です。", e);
            }

            // スレッドIDに対応するスレッド情報を取得
            ThreadModel thread =ThreadQuery.getThreadById(thId);
            
            // スレッド情報が取得できなかった場合は例外を投げる
            if (thread == null) {
                throw new NoContentException("指定されたスレッドは存在しません。", null);
            }

            // スレッドIDに紐づくコメント一覧を取得
            List<CommentModel> commentList =CommentQuery.getCommentList(thId);
            
            // JSPで使用するため、リクエストスコープに保存
            req.setAttribute("threadId", thId);
            req.setAttribute("thread", thread);
            req.setAttribute("commentList", commentList);
            
            // コメント一覧表示用JSPへフォワード
            rd = req.getRequestDispatcher("commentlistj");
            rd.forward(req, res);

        } catch (AppException e) {

            // ServletExceptionでラップして送出
            throw new ServletException(e.getMessage(), e);
        }
    }
}
