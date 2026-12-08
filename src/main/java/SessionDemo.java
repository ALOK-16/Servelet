import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/session")
public class SessionDemo extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        HttpSession session=req.getSession();
        if (session.isNew())
        {
            out.println("<h1> NEW SESSION GOT CREATED WITH ID:"+session.getId()+"</h1>");
        }
        else
        {
                out.println("<h2>EXISTING SESSION ONLY USING WITH SESSION ID:"+session.getId()+"</h2>");
        }
        String name=req.getParameter("name");
        String value=req.getParameter("value");
        session.setAttribute(name,value);
        session.setMaxInactiveInterval(120);
        RequestDispatcher rd= req.getRequestDispatcher("SessionForm.html");
        rd.include(req,resp);
    }
}
