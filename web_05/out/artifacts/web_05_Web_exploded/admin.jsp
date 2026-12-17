<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.model.User" %>
<html>
<head>
    <title>管理员界面</title>
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid #000;
            padding: 8px;
            text-align: center;
        }
        th {
            font-weight: bold;
        }
        .action-btn {
            padding: 2px 8px;
            font-size: 12px;
            margin: 0 2px;
            cursor: pointer;
            text-decoration: none; /* 去掉链接下划线 */
            color: black; /* 按钮字体颜色 */
            background-color: #f0f0f0; /* 按钮背景色 */
            border: 1px solid #767676; /* 按钮边框 */
            border-radius: 2px;
        }
        .action-btn:hover {
            background-color: #e0e0e0; /* 鼠标悬停变深 */
        }
    </style>
</head>
<body>
<!-- 顶部信息栏 -->
<h3 style="font-weight: normal;">管理员：${currentUser.username} <a href="login.jsp" style="text-decoration: none;">退出登录</a></h3>

<table>
    <tr>
        <th style="width: 15%;">用户名</th>
        <th style="width: 10%;">性别</th>
        <th style="width: 20%;">电话</th>
        <th style="width: 25%;">地址</th>
        <th style="width: 15%;">身份</th>
        <th style="width: 15%;">操作</th>
    </tr>
    <%
        List<User> allUsers = (List<User>) request.getAttribute("allUsers");
        if (allUsers != null) {
            for (User u : allUsers) {
    %>
    <tr>
        <td><%= u.getName() %></td>
        <td><%= u.getGender() %></td>
        <td><%= u.getPhone() %></td>
        <td><%= u.getAddress() %></td>
        <td><%= u.getRole() == 1 ? "管理员" : "普通用户" %></td>
        <td>
            <!-- 把“修改”按钮包在一个 <a> 标签里，带上当前用户的 id 跳转到 editUser.jsp -->
            <a href="editUser.jsp?id=<%= u.getId() %>" class="action-btn">修改</a>

            <!-- 删除按钮也是一样的，带 id 跳转到 DeleteUserServlet -->
            <a href="deleteUser?id=<%= u.getId() %>" class="action-btn" onclick="return confirm('确定要删除吗？');">删除</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>
</body>
</html>