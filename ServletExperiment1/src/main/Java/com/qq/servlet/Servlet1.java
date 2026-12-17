//package com.qq.servlet;
//
//import jakarta.servlet.ServletContext;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//import java.io.IOException;
//
//@WebServlet("/Servlet1")
//public class Servlet1 extends HttpServlet {
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // 获取ServletContext对象
//        ServletContext context = this.getServletContext();
//        // 获取当前count
//        Integer count = (Integer) context.getAttribute("count");
//        if (count == null) {
//            count = 1;
//        } else {
//            count++;
//        }
//        // 存入ServletContext
//        context.setAttribute("count", count);
//
//        // 设置响应编码
//        response.setContentType("text/html;charset=UTF-8");
//        response.getWriter().write("Servlet1已运行，当前计数为：" + count);
//    }
//}