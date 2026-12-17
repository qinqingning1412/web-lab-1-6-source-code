<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2026/10/29
  Time: 20:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.UUID" %>
<%
    // 生成一个唯一的 Token，存入 Session
    String token = UUID.randomUUID().toString();
    session.setAttribute("formToken", token);
%>
<html>
<head>
    <title>防重复提交</title>
</head>
<body>
<form action="LoginServlet2" method="post">
    用户名：<input type="text" name="username"><br><br>
    <%-- 隐藏域：把 Token 传给服务器 --%>
    <input type="hidden" name="token" value="<%= token %>">
    <input type="submit" value="提交">
</form>
</body>
</html>