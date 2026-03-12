<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>TTC Voice | トップ</title>

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

  <!-- Bootstrap Icon -->
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
  
  <!-- Google Fonts (Noto Sans)-->
  <link href="https://fonts.googleapis.com/css2?family=Noto+Sans+JP&display=swap" rel="stylesheet">

  <!-- 共通CSS -->
  <link rel="stylesheet" href="/css/common.css">

  <style>
    .hero {
      min-height: 100vh;
      display: grid;
      place-items: center;
      padding: 24px;
    }
    .title-box {
      text-align: center;
      max-width: 720px;
      width: 100%;
    }
    .sub { 
      color: #6c757d; 
      margin-bottom: 28px;   
      font-size: 1.4rem;   
      font-weight: 500;    
    }
    .go-btn { 
      padding: 22px 56px;
      font-size: 1.4rem;
      border-radius: 16px; 
      font-weight: 800; 
    }
  </style>
</head>

<body>
  <div class="hero">
  <div class="title-box">
  <img src="img/title.png" alt="TTC Voice" style="height:72px; width:auto; margin-bottom: 20px;">
  <div class="sub">みんなで話せる、ゆるい掲示板</div>

      <a href="threadlist" class="btn btn-info text-white go-btn">
        スレッド一覧へ</a>
    </div>
  </div>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>