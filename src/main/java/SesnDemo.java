import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/sesn")
public class SesnDemo extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        HttpSession hs = req.getSession();
        if (hs.isNew())
        {
            out.println("<h2>New Session got created with session ID:" + hs.getId() + "</h2>");
        } else
        {
            out.println("<h2>Existing Session only using with session ID:" + hs.getId() + "</h2>");
        }
        String name = req.getParameter("uname");
        String value = req.getParameter("uvalue");
        hs.setAttribute(name, value);
        //hs.setMaxInactiveInterval(120);
        RequestDispatcher rd = req.getRequestDispatcher("SessionForm1.html");
        rd.include(req, resp);
    }
}

