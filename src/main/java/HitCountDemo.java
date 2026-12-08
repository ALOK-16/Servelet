import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.Callable;
@WebServlet("/count")
public class HitCountDemo extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        ServletContext context = getServletContext();
        Integer Count = (Integer) context.getAttribute("hitcount");
        if (Count == null) {
            Count = 1;
        } else
        {
            Count++;
        }
        context.setAttribute("hitcount", Count);
        out.println("<h1>The number of requests is:" + Count + "</h1>");
        out.println("<h1>Request received from Safari:</h1> " + req.getRequestURI() +"</h1>");
       out.println("Request received from Safari: " + req.getRequestURI() + " at " + System.currentTimeMillis());
        out.println("Request URI: " + req.getRequestURI());
        out.println("User-Agent: " + req.getHeader("User-Agent"));



    }
}
