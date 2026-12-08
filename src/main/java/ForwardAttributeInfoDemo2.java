import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

@WebServlet("/attinfo2")
public class ForwardAttributeInfoDemo2 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
 resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        out.println("<h1>FORWARD REQUEST ATTRIBUTES</h1>");
        Enumeration e=req.getAttributeNames();
        while (e.hasMoreElements())
        {
            String name=(String) e.nextElement();
            Object value=req.getAttribute(name);
            out.println(name+"......."+value+"<br>");
        }
    }
}
