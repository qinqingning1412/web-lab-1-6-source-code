<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2026/10/29
  Time: 09:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // 销毁 Session
    session.invalidate();
    // 清除 Cookie
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie c : cookies) {
            if ("autoLoginUser".equals(c.getName())) {
                c.setMaxAge(0); // 立即失效
                c.setPath(request.getContextPath());
                response.addCookie(c);
            }
        }
    }
    // 跳回登录页
    response.sendRedirect("login.html");
%>
