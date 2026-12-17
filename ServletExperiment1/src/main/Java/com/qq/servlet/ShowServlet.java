//package com.qq.servlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@WebServlet("/showServlet")
//public class ShowServlet extends HttpServlet {
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // 1. 设置响应编码
//        response.setContentType("text/html;charset=UTF-8");
//
//        // 2. 从 request 域中获取 LoginServlet 传来的用户名
//        // 因为 LoginServlet 使用的是 forward（转发），所以数据可以共享
//        String username = (String) request.getAttribute("username");
//
//        // 注意：如果你在 LoginServlet 中没有设置 setAttribute，也可以用 getParameter
//        // 但在转发场景下，用 request.getAttribute 更加规范
//
//        // 3. 输出欢迎页面
//        response.getWriter().write("<h1>欢迎您： " + username + "</h1>");
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        this.doPost(request, response);
//    }
//}