import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/levelup")
public class HttpServletExample extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        PrintWriter out=resp.getWriter();
        out.println("<h1>THIS IS FROM doGet() method....</h1>");

    }
    public void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException
    {
        PrintWriter out=resp.getWriter();
        resp.setContentType("text/html");
        out.println("<h1>THIS IS FROM doPost() method....</h1>");

        String user=req.getParameter("uname");
        String sname=req.getParameter("sname");
        String age=req.getParameter("age");
        String db=req.getParameter("dob");
        DateFormat df=new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date dateofbirth=df.parse(db);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        String email=req.getParameter("mail");
        String password=req.getParameter("pass");
        out.println("HELLO BSDK:"+user);

    }
}
