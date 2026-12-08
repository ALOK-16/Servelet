import java.util.Date;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;


public class FirstServelet implements Servlet
{
    static
    {
        System.out.println("SERVLET CLASS LOADING");
    }
    public FirstServelet()
    {
        System.out.println("SERVLET INSTANTIATIOM");
    }
    public void init(ServletConfig config ) throws ServletException
    {
        System.out.println("init() method execution...");
    }
    public void service(ServletRequest req,ServletResponse resp) throws ServletException, IOException
    {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        resp.setContentType("text/html");
        System.out.println("service() method execution...");
        PrintWriter out=resp.getWriter();
        out.println("<h1> WELCOME TO ADV JAVA </h1>");
        out.println("<h6>MYSELF ALOK SHUKLA</h6>");
        out.println("<h1> THE SERVER TIME IS :"+new Date()+"</h1>");
        out.println("Servlet object hashcode: " + this.hashCode());
    }
    public void destroy()
    {
        System.out.println("destroy() method execution...");
    }
    public ServletConfig getServletConfig()
    {
        return null;
    }
    public String getServletInfo()
    {
        return "DEVELOPED BY ALOK";
    }
}

