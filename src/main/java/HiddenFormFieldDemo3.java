import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hff3")
public class HiddenFormFieldDemo3 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        String name = req.getParameter("uname");
        String age = req.getParameter("uage");
        String gfriend = req.getParameter("ugfriend");
        out.println("<h1>Your Total Information is:<br>");
         out.println("Name:"+name+"<br/>");
         out.println("Age:"+age+"<br/>");
         out.println("Girl Friend Name:"  +gfriend+ "<br/>");
         out.println("Thanks for providing Complete information</h1>");
    }
}
