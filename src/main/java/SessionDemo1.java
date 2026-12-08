import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.Enumeration;
@WebServlet("/showsession")
public class SessionDemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        HttpSession session=req.getSession(false);
        if (session==null)
        {
            out.println("<h1>NO SESSION INFORMATION IS AVAILABLE</h1>");
        }
        else
        {
            Enumeration e=session.getAttributeNames();
                out.println("<table border=2><tr><th>SESSION ATTRIBUTENAME</th><th>SESSION ATTRIBUTE VALUE</th></tr>");
            while (e.hasMoreElements())
            {
                String name = (String)e.nextElement();
                 String value = (String)session.getAttribute(name);
                 out.println("<tr><td>"+name+"</td><td>"+value+"</td></tr>");
            }
            out.println("</table>");
             long l1 = session.getCreationTime();
             long l2 = session.getLastAccessedTime();
             int l3 = session.getMaxInactiveInterval();
             out.println("<h3>THE CREATION TIME IS "+new Date(l1)+"</h3>");
             out.println("<h3>THE LAST ACCESSED TIME IS "+new Date(l2)+"</h3>");
             out.println("<h3>MAX INACTIVE INTERVAL IS :"+l3+"</h3>");
        }
    }
}
