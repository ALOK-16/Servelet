import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/incursess")
public class RequestInCurrentSession extends HttpServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        HttpSession session= req.getSession();
        Integer count=(Integer) session.getAttribute("hitcount");

            if (count==null)
            {
                count=1;
            }
            else
            {
                count++;
            }
        session.setAttribute("hitcount",count);
        out.println("<h1>The number of requests in the current session is:"+count+"</h1>");
    }

}
