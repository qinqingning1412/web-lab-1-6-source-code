<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>普通用户中心</title>
</head>
<body>
<h2>欢迎你，普通用户</h2>
<p>姓名：${currentUser.name}</p>
<p>性别：${currentUser.gender}</p>
<p>电话：${currentUser.phone}</p>
<p>地址：${currentUser.address}</p>
<button onclick="window.location.href='login.jsp'">退出登录</button>
</body>
</html>