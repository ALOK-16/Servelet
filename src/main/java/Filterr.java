import jakarta.servlet.*;

import java.io.IOException;
import java.io.PrintWriter;

public class Filterr implements Filter {
    public void init(FilterConfig config) throws ServletException
    {

    }

    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h1> This Line added by Filterr before processing of the request</h1>");
             chain.doFilter(req,resp);
         out.println("<h1> This Line added by Filterr After processing of the request</h1>");
    }

    public void destroy()
    {

    }
}
