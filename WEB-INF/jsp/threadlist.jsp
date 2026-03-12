<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%--JSTL タグライブラリ--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>TTC Voice | スレッド一覧</title>

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

  <!-- Bootstrap Icon -->
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
  
  <!-- Google Fonts (Noto Sans)-->
  <link href="https://fonts.googleapis.com/css2?family=Noto+Sans+JP&display=swap" rel="stylesheet">

  <!-- 共通CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

<style>
  .thread-card-link {
    color: inherit !important;
    text-decoration: none;
  }
  textarea.form-control {
    resize: none !important;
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
    <h3 class="m-0">スレッド一覧</h3>
    <div class="d-flex gap-2">
      <div class="d-flex align-items-center ms-auto">

        <!-- 検索フォーム -->
        <form action="threadlist" method="get"
              class="d-flex input-group mt-2 mt-md-0 ms-md-auto"
              role="search"
              style="max-width: 260px; width: 100%;">
          <input class="form-control"
                type="search"
                name="keyword"
                placeholder="タイトル検索"
                value="${param.keyword}">
          <button class="btn btn-light" type="submit">
            <i class="bi bi-search"></i>
          </button>
        </form>
      </div>
      
      <!-- ボタン類 -->
      <div class="d-flex gap-2">
        <a class="btn btn-light" data-bs-toggle="modal" data-bs-target="#createThreadModal">スレッド作成</a>
        <a href="./" class="btn btn-outline-light">トップに戻る</a>
      </div>
    </div>
  </div>
</div>

<!-- ヘッダー固定分の余白 -->
<main class="container" style="padding-top: 170px;">

  <!-- スレッドがない場合 -->
  <c:if test="${empty threadList}">
    <p class="text-muted">まだスレッドがありません。もしくは、タイトル検索の結果が１件もありませんでした。</p>
  </c:if>

  <!-- スレッド一覧表示 -->
  <c:forEach var="th" items="${threadList}">
    <div class="thread-card mb-3" onclick="location.href='commentlist?threadId=${th.id}'" style="cursor:pointer;">

      <!-- タイトルと編集削除は横並びに-->
      <div class="d-flex justify-content-between">

        <!-- タイトル -->
        <h4 class="card-title text-info mb-1 flex-grow-1">
          <c:out value="${th.title}" />
        </h4>
        <!-- 編集・削除 -->
        <c:if test="${th.uid == cookie.user_id.value}">
          <div class="ms-2 d-flex flex-column align-items-end">
            <div class="ms-2 d-flex align-items-start">
              <!-- 編集アイコン -->
              <a href="threadedit?threadId=${th.id}" class="text-secondary ms-3" style="text-decoration: none;">
                <i class="bi bi-pencil-square fs-5"></i>
              </a>
              <!-- 削除ボタン -->
              <form action="threaddelete" method="post" 
                    onsubmit="return confirm('このスレッドを削除すると、関連するコメントもすべて削除されます。\n本当に削除しますか？');">
                <input type="hidden" name="threadId" value="${th.id}">
                <button type="submit" class="btn p-0 border-0 bg-transparent text-secondary ms-3"
                        onclick="event.stopPropagation();">
                  <i class="bi bi-trash fs-5"></i>
                </button>
              </form>
            </div>
          </div>
        </c:if>
      </div>

      <!-- ユーザー名・日時・説明・コメント数 -->
      <p class="text-muted mb-2">
        <i class="bi bi-person me-1"></i>
        <c:out value="${th.uname}" />
        <span class="mx-2">|</span>
        <i class="bi bi-clock me-1"></i>
        <fmt:formatDate value="${th.date}" pattern="yyyy/MM/dd HH:mm" />
      </p>
      <p class="card-text mb-2">
        <c:out value="${th.description}" />
      </p>
      <p class="text-muted mb-1">
        <i class="bi bi-chat-dots"></i>
        ${th.cmCount}
      </p>
    </div>
  </c:forEach>

</main>

<!-- スレッド作成モーダル -->
<div class="modal fade" id="createThreadModal" tabindex="-1">
  <div class="modal-dialog modal-lg modal-dialog-centered">
    <div class="modal-content">

      <div class="modal-header bg-info text-white">
        <h5 class="modal-title">スレッド作成</h5>
        <button type="button" class="btn-close btn-close-white"
                data-bs-dismiss="modal"></button>
      </div>

      <div class="modal-body">
        <form action="threadcreate" method="post">
          <div class="mb-3">
            <label class="form-label">タイトル</label>
            <input type="text" name="title" id="titleInput" class="form-control" maxlength="100" required
              oninvalid="this.setCustomValidity('タイトルは必須です')"
              oninput="this.setCustomValidity('')">
          </div>

          <div class="mb-3">
            <label class="form-label">ユーザー名</label>
            <input type="text" name="uname" class="form-control" maxlength="30">
          </div>

          <div class="mb-3">
            <label class="form-label">スレッドの説明</label>
            <textarea name="description" class="form-control" rows="6" maxlength="500"></textarea>
          </div>

          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">キャンセル</button>
            <button type="submit" id="createBtn" class="btn bg-info text-white">作成</button>
          </div>
        </form>
      </div>

    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>