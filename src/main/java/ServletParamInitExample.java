import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

public class ServletParamInitExample extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out= resp.getWriter();
        out.println("<center><h1>Intialization Parameters</h1></center><hr>");
        ServletContext context=getServletContext();
        Enumeration e =context.getInitParameterNames();
        out.println("<table border=2><tr><th>Parameter Name</th><th>Parameter Value</th></tr>");
        while (e.hasMoreElements())
        {
            String pname = (String)e.nextElement();
             String pvalue = context.getInitParameter(pname);
             out.println("<tr><td>"+pname+"</td><td>"+pvalue+"</td></tr>");
        }
        out.println("</table>");
        out.println("</body></html>");
    }
}
