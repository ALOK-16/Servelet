import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ServletContextListenerDemo extends HttpServlet
{
public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
{
    PrintWriter out = resp.getWriter();
     out.println("<h1>The number of hits for this webapplication is:"+ContextListenerDemo1.count+"</h1>");
}
}
