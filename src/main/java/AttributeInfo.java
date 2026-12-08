import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.naming.Context;
import java.awt.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;
@WebServlet("/attinfo")
public class AttributeInfo extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        out.println("<h1>CONTEXT ATTRIBUTES</h1>");
        ServletContext context=getServletContext();
        context.setAttribute("alok","SCWCD");
        Enumeration e=context.getAttributeNames();
        while (e.hasMoreElements())
        {
            String name=(String) e.nextElement();
            Object value=context.getAttribute(name);
            out.println(name+"....."+value+"<br>");
        }
    }
}
