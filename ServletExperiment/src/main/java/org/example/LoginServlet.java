package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("张三".equals(username) && "123456".equals(password)) {
            // 图5：登录成功跳转到 ShowServlet
            response.sendRedirect("ShowServlet?username=" + username);
        } else {
            // 图6：失败提示。3秒后跳回。注意：这里还原了紫色的超链接（默认a标签就是紫色/蓝色带下划线）
            String html = "<div style='text-align: center; margin-top: 50px; font-size: 24px;'>" +
                    "用户名或密码错误,3秒后返回<a href='login.html' style='color: purple; text-decoration: underline;'>登录页面</a>" +
                    "</div>";
            response.getWriter().write(html);
            // 核心：3秒后自动跳转
            response.setHeader("refresh", "3;url=login.html");
        }
    }
}