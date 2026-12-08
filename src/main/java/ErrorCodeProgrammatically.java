import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ErrorCodeProgrammatically extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        String name=req.getParameter("naam");
        if (name.equals("Alok"))
        {
            out.println("<h1>your authentication is correct...you can avail the facilities</h1>");
        }
        else
        {
            resp.sendError(401);
        }
    }

}
