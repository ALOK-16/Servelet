import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/cookie1")
public class CookieDemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String name=req.getParameter("uname");
        String value=req.getParameter("uvalue");
        Cookie cookie=new Cookie("name","value");
        cookie.setMaxAge(180);
        resp.addCookie(cookie);
        out.println("<h1>COOKIE ADDED SUCCESSFULLY</h1>");
        RequestDispatcher rd=req.getRequestDispatcher("Cookiie.html");
        rd.forward(req,resp);
    }
}
