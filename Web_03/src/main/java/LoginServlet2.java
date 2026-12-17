import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginServlet2")
public class LoginServlet2 extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 获取页面传过来的 Token 和 Session 里存的 Token
        String clientToken = request.getParameter("token");
        String serverToken = (String) request.getSession().getAttribute("formToken");

        // 如果 Session 里的 Token 是 null，或者两个不一致，就是重复提交
        if (serverToken == null || !serverToken.equals(clientToken)) {
            response.getWriter().write("<h2>请不要重复提交！</h2>");
            return;
        }

        // 验证通过，立刻销毁 Session 里的 Token（让它只能用一次）
        request.getSession().removeAttribute("formToken");

        // 显示成功信息
        String username = request.getParameter("username");
        response.getWriter().write("<h2 style='color:red;'>欢迎" + username + "使用XXX系统</h2>");
    }
}