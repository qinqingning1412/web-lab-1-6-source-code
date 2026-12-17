<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dao.UserDao" %>
<%@ page import="com.model.User" %>
<html>
<head>
    <title>修改用户信息</title>
</head>
<body>
<%
    // 1. 拿到刚才通过地址栏传来的 id 参数
    String idStr = request.getParameter("id");
    if (idStr == null || idStr.isEmpty()) {
        out.print("参数错误，找不到用户！");
        return;
    }
    int id = Integer.parseInt(idStr);

    // 2. 去数据库里把这个人查出来
    UserDao dao = new UserDao();
    User user = dao.getUserById(id);

    if (user == null) {
        out.print("用户不存在！");
        return;
    }
%>

<h3>修改用户信息</h3>

<!-- 表单提交给 UpdateUserServlet -->
<form action="updateUser" method="post">
    <!-- 隐藏域，用来把 id 偷偷传过去 -->
    <input type="hidden" name="id" value="<%= user.getId() %>">

    <!-- 账号（只读，不能改） -->
    账号：<input type="text" value="<%= user.getUsername() %>" readonly style="background-color: #f0f0f0;"><br><br>

    <!-- 密码（虽然图里是黑点，但我们要能修改，所以用 type="password"） -->
    密码：<input type="password" name="password" value="<%= user.getPassword() %>"><br><br>

    <!-- 性别 -->
    性别：
    <input type="radio" name="gender" value="男" <%= "男".equals(user.getGender()) ? "checked" : "" %>> 男
    <input type="radio" name="gender" value="女" <%= "女".equals(user.getGender()) ? "checked" : "" %>> 女
    <br><br>

    <!-- 电话 -->
    电话：<input type="text" name="phone" value="<%= user.getPhone() %>"><br><br>

    <!-- 地址 -->
    地址：<input type="text" name="address" value="<%= user.getAddress() %>"><br><br>

    <!-- 姓名（虽然图5没显示，但我们的数据库有，这里加上，方便管理） -->
    姓名：<input type="text" name="name" value="<%= user.getName() %>"><br><br>

    <!-- 状态（身份） -->
    状态：
    <input type="radio" name="role" value="1" <%= user.getRole() == 1 ? "checked" : "" %>> 管理员
    <input type="radio" name="role" value="0" <%= user.getRole() == 0 ? "checked" : "" %>> 普通用户
    <br><br>

    <input type="submit" value="更新">
    <input type="reset" value="重置">
</form>
</body>
</html>