import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/cookie3")
public class CookieDemo3 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        String name=req.getParameter("uname");
        String value=req.getParameter("uvalue");
        Cookie cookie=new Cookie("name","value");
        cookie.setMaxAge(120);
        resp.addCookie(cookie);
        out.println("<h1>Cokkie Added Successfully</h1>");
        RequestDispatcher rd=req.getRequestDispatcher("Cookiie1.html");
        rd.include(req,resp);

    }
}
