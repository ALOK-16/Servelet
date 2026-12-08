import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/cookie2")
public class CookieDemo2 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        Cookie [] cookies= req.getCookies();
        if (cookies==null)
        {
            out.println("<h2> No cookies are associated with the request</h2>");
        }
        else
        {
            out.println("<table border=2><tr><th>Cookie Name</th><th>Cookie Value</th></tr>");

        }
        for ( Cookie C1:cookies)
        {
          String name=C1.getName();
          String value=C1.getValue();
            out.println("<tr><td>"+name+"</td><td>"+value+"</td></tr>");
        }
        out.println("</table>");
    }

}
