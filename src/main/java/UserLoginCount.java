import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/usercount")
public class UserLoginCount extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        ServletContext context = req.getServletContext();
        Integer count = (Integer) context.getAttribute("usercount");
        HttpSession session = req.getSession();
        if (session.isNew()) {
            if (count == null) {
                count = 1;
            } else
            {
                count++;
            }
            context.setAttribute("usercount", count);
        }
            out.println("<h1>The no of users login into our application :" + count + "</h1>");
    }
}
