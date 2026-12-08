import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ServletRequestAttributeListenerDemo extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        req.setAttribute("Alok","spring");
        req.setAttribute("sahil","sql");
        req.removeAttribute("sahil");
        req.setAttribute("Alok","spring boot");
        out.println("<h1>This is ServletRequestAttributeListener Demo </h1>");

    }
}
