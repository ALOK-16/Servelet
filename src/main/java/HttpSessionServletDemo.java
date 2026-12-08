import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

public class HttpSessionServletDemo extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        HttpSession hs=req.getSession();
        hs.setMaxInactiveInterval(120);
        out.println("<h1>THE NUMBER OF USERS ONLINE IS:"+HttpSessionListenerDemo.count+"</h1>");

    }
}
