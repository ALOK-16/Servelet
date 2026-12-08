import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/inc1")
public class IncludeDemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        out.println("<h1>Hello this is first servlet</h1>");
        RequestDispatcher rd=req.getRequestDispatcher("/inc2");
        rd.include(req,resp);
        out.println("<h1>Hi this is first servlet again !!!!!</h1>");
    }
}
