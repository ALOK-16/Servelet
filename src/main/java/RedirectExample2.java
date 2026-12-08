import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/test2")
public class RedirectExample2 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        PrintWriter out=resp.getWriter();
        resp.setContentType("text/html");
        String name=getServletName();
        out.println("<h6>HI THIS IS SECOND SERVLET AND THE NAEM OF SERVLET IS :</h1>"+"<h1>"+name+"</h1>");

    }
}
