<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Danh sách phim </title>
</head>
<body>
<h1> Danh sách phim đang chiếu </h1>
<c:forEach var="movie" items="${movies}">
    <div>
    <h3> ${movie.title}</h3>
    <p> Đạo diễn: ${movie.director}</p>
    <p> Đạo diễn: ${movie.genre}</p>
   <a href="/detailMovie/${movie.id}"> Xem chi tiết</a>
    </div>
</c:forEach>
</body>
</html>
