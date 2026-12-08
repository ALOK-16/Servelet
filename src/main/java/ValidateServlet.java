import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@WebServlet("/reqdis")
public class ValidateServlet extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        String name=req.getParameter("uname");
        String password=req.getParameter("pwd");
        if (name.equals("ALOK" )&& password.equals("NOTYOURREQULARONE"))
        {
            ServletContext context= req.getServletContext();
            RequestDispatcher rd=context.getRequestDispatcher("/inbox.jsp");
            rd.forward(req,resp);
        }
        else
        {
            RequestDispatcher rd= req.getRequestDispatcher("/ReqDisError.jsp");
            rd.forward(req,resp);
        }
    }
}
