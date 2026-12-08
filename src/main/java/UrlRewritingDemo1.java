import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/urlrewriting1")
public class UrlRewritingDemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String name=req.getParameter("uname");
        out.println("<h1>Welcome to SPILIN Software Solutions</h1>");
        //out.println("<a href=/SERVELET/urlrewriting2?name="+name+">Click here to get user name</a>");
        String url="/SERVELET/urlrewriting2?name="+name;
        String encodedurl=resp.encodeURL(url);
        out.println("<a href='" + encodedurl + "'>Click here to get user name</a>");
    }
}
