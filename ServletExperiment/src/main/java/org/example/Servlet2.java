package org.example;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/Servlet2")
public class Servlet2 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        ServletContext context = this.getServletContext();
        Integer count = (Integer) context.getAttribute("count");
        if (count == null) {
            count = (Integer) 0;
        }

        // 这里精确还原截图1、2、3的样式：文字居中，数字红色且字号大
        String html = "<div style='text-align: center; margin-top: 50px; font-size: 24px;'>" +
                "Servlet1被访问过<span style='color: red; font-size: 36px; font-weight: bold;'>" + count + "</span>次" +
                "</div>";
        response.getWriter().write(html);
    }
}