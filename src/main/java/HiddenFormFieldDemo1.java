import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/hff1")
public class HiddenFormFieldDemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        String name=req.getParameter("uname");
        out.println("<h1>Welcome "+name+"<br>");
        out.println("Please provide your age<br>");
        out.println("<form action='/SERVELET/hff2'>");
        out.println("<input type='hidden' name='uname' value=' "+name+" '>");
        out.println("Enter Age:<input type='text' name='age'><br>");
        out.println("<input type='submit' value='submit age'>");
        out.println("</form>");
    }

}
