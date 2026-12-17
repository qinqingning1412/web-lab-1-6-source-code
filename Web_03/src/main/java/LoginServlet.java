import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 设置编码，防止中文乱码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 获取表单提交的用户名和勾选状态
        String username = request.getParameter("username");
        String autoLogin = request.getParameter("autoLogin");

        // 情况1：没有输入用户名
        if (username == null || username.trim().isEmpty()) {
            response.getWriter().write("请输入用户名登录，2秒后跳回...");
            response.setHeader("Refresh", "2;URL=login.html");
            return;
        }

        // 情况2：用户名不是“张三”（模拟输入错误）
        if (!"张三".equals(username.trim())) {
            response.getWriter().write("用户名错误，2秒后跳回...");
            response.setHeader("Refresh", "2;URL=login.html");
            return;
        }

        // 情况3：登录成功
        // 把用户名存入 Session，让 welcome.jsp 能读取到
        request.getSession().setAttribute("loginUser", username.trim());

        // 如果勾选了自动登录，就写入 Cookie
        if ("yes".equals(autoLogin)) {
            Cookie cookie = new Cookie("autoLoginUser", username.trim());
            cookie.setMaxAge(60 * 60 * 24 * 7); // 保存 7 天
            // 注意这里路径的写法，确保整个项目都能读到
            cookie.setPath(request.getContextPath());
            response.addCookie(cookie);
        }

        // 登录成功，跳转到欢迎页
        response.sendRedirect("welcome.jsp");
    }
}