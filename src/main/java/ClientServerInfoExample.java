import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/metadata")
public class ClientServerInfoExample extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        PrintWriter out=resp.getWriter();
       // resp.setContentType("html/text");
        out.println("<h1>Client Host:"+req.getRemoteHost()+"</h1>");
        out.println("<h1>Client ip Address:"+req.getRemoteAddr()+"</h1>");
        out.println("<h1>Client Port:"+req.getRemotePort()+"</h1>");
        out.println("<h1>Server Name:"+req.getServerName()+"</h1>");
        out.println("<h1>Server Port:"+req.getServerPort()+"</h1>");
    }
}
