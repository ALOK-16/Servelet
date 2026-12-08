import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;
@WebServlet("/showsesn")
public class SesnDemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
         out.println("<h1>Request Headers Information</h1></hr>");
         out.println("<table border=2><tr><th>HeaderName</th><th>Header values</th></tr>");
             Enumeration e = req.getHeaderNames();
         while(e.hasMoreElements())
         {
         String hname = (String)e.nextElement();
         out.println("<tr><td>"+hname+"</td><td>"+ req.getHeader(hname)+"</td></tr>");
         }
         out.println("</table></body></html>");
         }
    }

