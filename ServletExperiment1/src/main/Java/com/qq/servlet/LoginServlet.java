//package com.qq.servlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@WebServlet("/loginServlet")
//public class LoginServlet extends HttpServlet {
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // 1. 设置请求和响应的编码，防止中文乱码
//        request.setCharacterEncoding("UTF-8");
//        response.setContentType("text/html;charset=UTF-8");
//
//        // 2. 获取表单提交的参数
//        String username = request.getParameter("username");
//        String password = request.getParameter("password");
//
//        // 3. 判断用户名和密码
//        if ("张三".equals(username) && "123456".equals(password)) {
//            // 4. 登录成功，使用请求转发（Forward）跳转到 ShowServlet
//            // 注意：转发是在服务器内部进行的，浏览器地址栏不会变
//            // 4. 登录成功，将用户名存入 request 域
//            request.setAttribute("username", username);
//            request.getRequestDispatcher("/showServlet").forward(request, response);
//        } else {
//            // 5. 登录失败，直接输出错误提示和自动跳转的脚本
//            // 使用 response.getWriter() 输出 HTML + JavaScript
//            String html = "<!DOCTYPE html>" +
//                    "<html><head><meta charset='UTF-8'><title>登录失败</title></head>" +
//                    "<body style='text-align:center; margin-top:100px;'>" +
//                    "<h2 style='color:red;'>用户名或密码错误,3秒后返回登录页面</h2>" +
//                    // JavaScript 定时器，3秒后执行 location.href 跳转
//                    "<script>setTimeout(function(){ window.location.href='login.html'; }, 3000);</script>" +
//                    "</body></html>";
//            response.getWriter().write(html);
//        }
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        this.doPost(request, response);
//    }
//}