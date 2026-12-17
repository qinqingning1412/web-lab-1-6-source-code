package org.example;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/Servlet1")
public class Servlet1 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletContext context = this.getServletContext();
        Integer count = (Integer) context.getAttribute("count");
        count = (Integer) ((count == null) ? 1 : count + 1);
        context.setAttribute("count", count);

        // 为了不干扰截图，这里只给一个简单的提示，用户可以刷新Servlet2查看
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().write("Servlet1访问成功！请去查看Servlet2");
    }
}