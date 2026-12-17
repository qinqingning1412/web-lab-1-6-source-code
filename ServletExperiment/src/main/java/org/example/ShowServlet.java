package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ShowServlet")
public class ShowServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // 接收参数 (Tomcat 10+ 默认UTF-8解码)
        String username = request.getParameter("username");
        if (username == null || username.isEmpty()) {
            username = "未知用户";
        }

        // 图5：显示欢迎语，字体稍大
        String html = "<div style='margin-top: 50px; font-size: 28px; font-weight: bold;'>欢迎您：" + username + "</div>";
        response.getWriter().write(html);
    }
}