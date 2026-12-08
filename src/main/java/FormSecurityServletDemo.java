import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class FormSecurityServletDemo extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        out.println("<h1>Get:After Authentication only we can access this servlet</h1>");
    }
    public void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        out.println("<h1>POST:After Authentication only we can access this servlet</h1>");
    }
}
