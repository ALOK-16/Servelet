import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/METADATA/*")
public class MetaDataOfUrl extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        PrintWriter out=resp.getWriter();
        resp.setContentType("text/html");
        resp.setContentType("text/html");
        out.println("<h1>REQUEST URL:"+req.getRequestURL()+"</h1>");
        out.println("<h1>REQUEST URI:"+req.getRequestURI()+"</h1>");
        out.println("<h1>CONTEXT PATH:"+req.getContextPath()+"</h1>");
        out.println("<h1>SERVLET PATH:"+req.getServletPath()+"</h1>");
        out.println("<h1>PATH INFO:"+req.getPathInfo()+"</h1>");
        out.println("<h1>QUERY STRING:"+req.getQueryString()+"</h1>");
    }
}
