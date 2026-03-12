<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>TTC Voice | スレッド編集</title>

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

  <!-- Bootstrap Icon -->
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

  <!-- Google Fonts -->
  <link href="https://fonts.googleapis.com/css2?family=Noto+Sans+JP&display=swap" rel="stylesheet">

  <!-- 共通CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

  <style>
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
    <h3 class="m-0">スレッド編集</h3>
    <a href="threadlist" class="btn btn-outline-light">スレッド一覧へ戻る</a>
  </div>
</div>

<!-- ヘッダー固定分の余白 -->
<main class="container" style="padding-top: 170px;">

  <form action="threadupdate" method="post">

    <%-- 編集対象のIDを hidden で送る --%>
    <input type="hidden" name="thId" value="${thread.id}">

    <div class="mb-3">
      <label class="form-label">タイトル</label>
      <input type="text" name="title" id="titleInput" class="form-control" maxlength="100" required
              oninvalid="this.setCustomValidity('タイトルは必須です')"
              oninput="this.setCustomValidity('')"
             value="${thread.title}">
    </div>

    <div class="mb-3">
      <label class="form-label">ユーザー名</label>
      <input type="text" name="uname" class="form-control"
             maxlength="30" value="${thread.uname}">
    </div>

    <div class="mb-3">
      <label class="form-label">スレッドの説明</label>
      <textarea name="description" class="form-control" rows="6" maxlength="500">${thread.description}</textarea>
    </div>

    <div class="d-flex justify-content-end gap-2">
      <a href="threadlist" class="btn btn-secondary">キャンセル</a>
      <button type="submit" class="btn bg-info text-white">更新する</button>
    </div>

  </form>

</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>