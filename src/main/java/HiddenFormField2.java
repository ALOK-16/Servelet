import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hff2")
public class HiddenFormField2 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        String name=req.getParameter("uname");
        String age=req.getParameter("age");
        out.println("<h1>Hi "+name+" Plz enter your Girl Friend Name...");
        out.println("<form action='/SERVELET/hff3'>");
        out.println("<input type='hidden' name='uname' value='"+name+"'>");
        out.println("<input type='hidden' name='uage' value='"+age+"'>");
        out.println("Enter Girl Friend Name:<input type='text' name='ugfriend'><br>");
        out.println("<input type='submit' value='submit Girl Friend Name'>");
        out.println("</form>");

    }
}
