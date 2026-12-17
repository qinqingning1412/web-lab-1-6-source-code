<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册界面</title>
</head>
<body>
<h2>用户注册</h2>
<!-- 注意 action 指向我们马上要写的 RegisterServlet -->
<form action="register" method="post">
    账号：<input type="text" name="username" required><br><br>
    密码：<input type="password" name="password" required><br><br>
    确认密码：<input type="password" name="confirmPassword" required><br><br>
    性别：
    <input type="radio" name="gender" value="男" checked> 男
    <input type="radio" name="gender" value="女"> 女
    <br><br>
    电话：<input type="text" name="phone"><br><br>
    地址：<input type="text" name="address"><br><br>
    <!-- 图2里注册页面没有“姓名”输入框，这里加一个，不然数据库的name字段是空的 -->
    姓名：<input type="text" name="name" value="新用户"><br><br>

    <input type="submit" value="注册">
    <input type="reset" value="重置">
    <a href="login.jsp">登录</a>
</form>
</body>
</html>