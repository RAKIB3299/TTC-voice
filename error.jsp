<%@ page pageEncoding="UTF-8"
    isErrorPage="true"
    contentType="text/html; charset=UTF-8" %>
<%--JSTL タグライブラリ--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>TTC Voice | エラー</title>

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

  <!-- Bootstrap Icon -->
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
  
  <!-- Google Fonts (Noto Sans)-->
  <link href="https://fonts.googleapis.com/css2?family=Noto+Sans+JP&display=swap" rel="stylesheet">

  <!-- 共通CSS -->
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

</head>

<body>

<!-- 固定ヘッダー -->
<header class="py-4 mb-4 bg-white border-bottom fixed-top">
  <div class="container d-flex justify-content-center align-items-center">
    <img src="${pageContext.request.contextPath}/img/title.png" alt="title" style="height:48px;">
  </div>
</header>

<main class="container" style="padding-top: 140px; max-width: 700px;">

  <div class="comment-card shadow-sm">
    <div class="card-body">

      <div class="alert alert-danger">
        <i class="bi bi-exclamation-triangle-fill me-2"></i>
        <strong>エラーが発生しました</strong>
      </div>

      <p class="mb-4">
          <c:out value="${pageContext.exception.message}" default="予期せぬエラーが発生しました。" />
      </p>

      <div class="text-center">
        <a href="javascript:history.back()" class="btn bg-info text-white px-4">
        元のページに戻る
        </a>
      </div>
    </div>
  </div>

</main>

</body>
</html>
