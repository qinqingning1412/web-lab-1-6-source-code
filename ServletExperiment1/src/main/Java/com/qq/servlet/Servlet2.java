//package com.qq.servlet;
//
//import jakarta.servlet.ServletContext;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//import java.io.IOException;
//
//@WebServlet("/Servlet2")
//public class Servlet2 extends HttpServlet {
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // 设置响应编码
//        response.setContentType("text/html;charset=UTF-8");
//
//        // 获取ServletContext对象
//        ServletContext context = this.getServletContext();
//        Integer count = (Integer) context.getAttribute("count");
//
//        if (count == null) {
//            count = 0;
//        }
//
//        // 显示结果
//        response.getWriter().write("<h2>Servlet1被访问过 <span style='color:red;font-size:30px;'>" + count + "</span> 次</h2>");
//    }
//}