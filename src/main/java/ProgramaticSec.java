import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

public class ProgramaticSec extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String name = req.getRemoteUser();
        out.println("<h1>Hi .." + name + "</h1><br>");
        if (req.isUserInRole("batman"))
        {

            out.println("<h1>This is BATMAN Home Page</h1>");
        } else
        {
            out.println("<h1>This is Others Home Page</h1>");
        }

    }

    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        doGet(req, resp);
    }

}

