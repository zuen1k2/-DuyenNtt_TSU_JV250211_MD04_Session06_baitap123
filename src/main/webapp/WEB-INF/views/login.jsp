<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> login </title>
</head>
<body>
  <h2> Đăng Nhập</h2>
  <form action="login" method="post">
  <label for="username"> Tên đăng nhập </label>
  <br/>
    <input type="text" name="username"/>
      <br/>
    <label for="password"> Mật khẩu </label>
    <br/>
    <input type="text" name="password" />
      <br/>
   <button type="submit">  Đăng Nhập</button>
  </form>
<c:if test="${not empty error}">
  <div style="color:red;"> ${error}</div>
</c:if>
<c:if test="${not empty message}">
  <script> alert("${message}");</script>
</c:if>
</body>
</html>
