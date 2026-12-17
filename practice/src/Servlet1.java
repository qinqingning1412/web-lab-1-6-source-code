import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

    @WebServlet("/Servlet1")
    public class Servlet1 extends HttpServlet {
        @Override
        protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            // 获取ServletContext对象
            ServletContext context = this.getServletContext();
            // 获取当前次数
            Integer count = (Integer) context.getAttribute("count");
            if (count == null) {
                count = 0;
            }
            count++;
            // 将新的次数存入ServletContext
            context.setAttribute("count", count);

            // 给用户一个反馈（非必须，这里简单输出）
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("Servlet1已运行，当前访问次数已+1");
        }

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            doGet(request, response);
        }
    }

