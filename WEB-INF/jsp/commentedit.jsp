<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>TTC Voice | コメント編集</title>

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
    <h3 class="m-0">コメント編集</h3>
    <a href="commentlist?threadId=${comment.thId}" class="btn btn-outline-light">コメント一覧へ戻る</a>
  </div>
</div>

<!-- ヘッダー固定分の余白 -->
<main class="container" style="padding-top: 170px;">

  <form action="commentupdate" method="post">

    <%-- 編集対象のIDを hidden で送る --%>
    <input type="hidden" name="cmId" value="${comment.id}">

    <div class="mb-3">
      <label class="form-label">ユーザー名</label>
      <input type="text" name="uname" class="form-control"
             maxlength="30" value="${comment.uname}">
    </div>

    <div class="mb-3">
      <label class="form-label">コメント</label>
      <textarea name="talk" class="form-control" rows="6" maxlength="500" required
        oninvalid="this.setCustomValidity('コメントは必須です')"
        oninput="this.setCustomValidity('')">${comment.talk}</textarea>
    </div>

    <div class="d-flex justify-content-end gap-2">
      <a href="commentlist?threadId=${comment.thId}" class="btn btn-secondary">キャンセル</a>
      <button type="submit" class="btn bg-info text-white">更新する</button>
    </div>

  </form>

</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>