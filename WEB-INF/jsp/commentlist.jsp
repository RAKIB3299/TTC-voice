<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%--JSTL タグライブラリ--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>TTC Voice | コメント一覧</title>

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

  <!-- Bootstrap Icon -->
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

  <!-- Google Fonts -->
  <link href="https://fonts.googleapis.com/css2?family=Noto+Sans+JP&display=swap" rel="stylesheet">

  <!-- 共通CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

  <style>
  .comment-text {
    font-size: 1.1rem;
  }

  /* comment form container */
  .comment-form {
    position: fixed;
    bottom: 24px;
    left: 50%;
    transform: translateX(-50%);
    width: 90%;
    max-width: 700px;
    background-color: #cfeef7;
    padding: 12px;
    border-radius: 16px;
    box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    z-index: 10;
  }

  /* horizontal layout */
  .comment-form form {
    display: flex;
    align-items: flex-start;
    height: 48px;
    gap: 10px;
  }

  /* remove bootstrap spacing */
  .comment-form .mb-2 {
    margin-bottom: 0;
  }

  /* username input */
  .comment-form input[name="uname"] {
    min-width: 110px;
    flex: 0 0 auto;
    height: 48px;
    padding: 10px 12px;
    border-radius: 24px;
    border: 2px solid #9fd4e6;
    line-height: 1.6;
  }

  .comment-form input[name="uname"]::placeholder {
    color: #8bb8cc;
  }

  /* comment textarea */
  .comment-form textarea[name="talk"] {
    flex: 1;
    min-width: 430px;
    resize: none;
    height: 48px;
    padding: 10px 14px;
    border-radius: 24px;
    border: 2px solid #9fd4e6;
    line-height: 1.6;
  }

  .comment-form textarea[name="talk"]::placeholder {
    color: #8bb8cc;
  }
  .comment-form textarea {
    resize: none;
    overflow: hidden;
  }
  
  .comment-form input,
  .comment-form textarea {
    -webkit-appearance: none;
    -moz-appearance: none;
    appearance: none;
  }

  /* submit button */
  .comment-form button[type="submit"] {
    background-color: #00a3d9;
    color: #ffffff;
    border: none;
    height: 48px;
    border-radius: 24px;
    padding: 10px 22px;
    white-space: nowrap;
  }
  .comment-form button[type="submit"]:hover {
    background-color: #008fc2;
  }

  </style>
</head>

<body>

<!-- 固定ヘッダー -->
<header class="py-4 mb-4 bg-white border-bottom fixed-top">
  <div class="container d-flex justify-content-center align-items-center">
    <a href="./">
      <img src="${pageContext.request.contextPath}/img/title.png" alt="title" style="height:48px; width:auto;">
    </a>
  </div>
</header>

<!-- 固定サブヘッダー -->
<div class="fixed-top bg-info text-white" style="top: 84px;">
  <div class="container d-flex justify-content-between align-items-center py-3">
    <h3 class="m-0">コメント一覧</h3>
    <a href="${pageContext.request.contextPath}/threadlist" class="btn btn-outline-light">スレッド一覧へ戻る</a>
  </div>
</div>

<!-- ヘッダー分の余白 -->
<main class="container" style="padding-top: 170px; padding-bottom: 200px;">

  <!-- スレッドタイトル -->
  <div class="thread-card-cm mb-3">
    <h4 class="card-title text-info mb-1">
      <c:out value="${thread.title}" />
    </h4>
    <p class="text-muted mb-2">
      <i class="bi bi-person me-1"></i>
      <c:out value="${thread.uname}" />
      <span class="mx-2">|</span>
      <i class="bi bi-clock me-1"></i>
      <fmt:formatDate value="${thread.date}" pattern="yyyy/MM/dd HH:mm" />
    </p>
    <p class="card-text mb-2">
      <c:out value="${thread.description}" />
    </p>
    <p class="text-muted mb-1">
      <i class="bi bi-chat-dots"></i>
      ${thread.cmCount}
    </p>
  </div>

  <!-- コメントがない場合 -->
  <c:if test="${empty commentList}">
    <p class="text-muted">まだコメントがありません。最初のコメントを投稿してみましょう！</p>
  </c:if>
 
  <!-- コメント一覧表示 -->
  <c:forEach var="cm" items="${commentList}">
    <div class="comment-card mb-3">
   
      <!-- コメントと編集削除は横並びに-->
      <div class="d-flex justify-content-between">

        <!-- コメント -->
        <p class="comment-text flex-grow-1">
          <c:out value="${cm.talk}" />
        </p>
        <!-- 編集・削除 -->
        <c:if test="${cm.uid eq cookie.user_id.value}">
          <div class="ms-2 d-flex flex-column align-items-end">
            <div class="ms-2 d-flex align-items-start">
              <!-- 編集アイコン -->
              <a href="commentedit?commentId=${cm.id}" class="text-secondary ms-3" style="text-decoration: none;">
                <i class="bi bi-pencil-square fs-5"></i>
              </a>
              <!-- 削除ボタン -->
              <form action="commentdelete" method="post" 
                    onsubmit="return confirm('コメントを削除します。\nよろしいですか？');">
                <input type="hidden" name="commentId" value="${cm.id}">
                <button type="submit" class="btn p-0 border-0 bg-transparent text-secondary ms-3">
                  <i class="bi bi-trash fs-5"></i>
                </button>
              </form>
            </div>
          </div>
        </c:if>
      </div>

      <!-- ユーザー名・日時 -->
      <p class="comment-meta">
        <i class="bi bi-person"></i>
        <c:out value="${cm.uname}" />
        <span class="mx-2">|</span>
        <i class="bi bi-clock"></i>
        <fmt:formatDate value="${cm.date}" pattern="yyyy/MM/dd HH:mm" />
      </p>
    </div>
  </c:forEach>

</main>

<!-- コメント投稿フォーム -->
<div class="comment-form">
  <form action="commentcreate" method="post">

    <%-- 「どのスレッドに投稿するか」をサーバーに伝えるための隠しパラメータ --%>
    <input type="hidden" name="threadId" value="${threadId}">

    <div class="mb-2">
      <input type="text" name="uname" class="form-control" placeholder="ユーザー名" maxlength="30">
    </div>

    <div class="mb-2">
      <textarea name="talk" class="form-control" rows="3" placeholder="コメントを入力してください" maxlength="500" required
        oninvalid="this.setCustomValidity('コメントは必須です')"
        oninput="this.setCustomValidity('')"></textarea>
    </div>

    <div class="text-end">
      <button type="submit" class="btn bg-info text-white px-4">
        投稿する
      </button>
    </div>

  </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>