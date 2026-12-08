import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/test")
public class GenricServletExample extends GenericServlet
{
    public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException
    {
        PrintWriter out=resp.getWriter();
        resp.setContentType("text/html");
        out.println("<h6>ALOK</h6>");
        out.println("Servlet object hashcode: " + this.hashCode());
    }

}
