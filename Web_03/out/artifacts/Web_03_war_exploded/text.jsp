<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2026/10/29
  Time: 20:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>实验题2</title>
</head>
<body>
<%-- 如果参数 content 有值，说明已经提交过了 --%>
<c:choose>
    <c:when test="${not empty param.content}">
        <p>内容为：${param.content}</p>
    </c:when>
    <%-- 否则显示表单 --%>
    <c:otherwise>
        <form method="post" action="text.jsp">
            输入内容：<input type="text" name="content" required>
            <input type="submit" value="提交">
        </form>
    </c:otherwise>
</c:choose>
</body>
</html>
