import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

public class InitParamExample extends HttpServlet{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");
        out.println("<center><h1>Intialization Parameters</h1></center><hr>");
        Enumeration e = getInitParameterNames();
        out.println("<table border=2><tr><th>Parameter Name</th><th>Parameter Value</th> </tr>");

        while (e.hasMoreElements())
        {
           String paraname = (String) e.nextElement();
           String paravalue = getInitParameter(paraname);
            out.println("<tr><td>" + paraname + "</td><td>" + paravalue + "</td></tr>");

        }
        out.println("</table>");
        out.println("</body></html>");
    }
}
