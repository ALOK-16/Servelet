import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ServletRequestListenerDemo extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h1>THIS IS THE REQUESTLISTNERDEMO SERVLET</h1>");
        out.println("<h1>THE NUMBER OF HIT FOR THIS WEB APPLICATION IS: " + RequestListenerDemo.count+"</h1>");

    }
}
