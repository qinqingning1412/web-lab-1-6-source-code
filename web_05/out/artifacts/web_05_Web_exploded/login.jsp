<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录界面</title>
</head>
<body>
<h2>系统登录</h2>
<!-- 这里的 action="login" 对应 LoginServlet 的 @WebServlet("/login") -->
<form action="login" method="post">
    账号：<input type="text" name="username" required><br><br>
    密码：<input type="password" name="password" required><br><br>
    <input type="submit" value="登录">
    <a href="register.jsp">注册</a>
</form>
<!-- 显示错误提示信息 -->
<span style="color: red;">${msg}</span>
</body>
</html>