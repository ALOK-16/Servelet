import jakarta.servlet.*;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Filter;

public class DemoFilter implements Filter
{
    public void init(FilterConfig conf) throws ServletException
    {

    }
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain fc) throws ServletException, IOException
    {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h1>This line added by Demo Filter before processing the request</h1>");

        fc.doFilter(req,resp);
         out.println("<h1>This line added by Demo Filter after processing the request</h1>");
    }
    public void destroy()
    {

    }

}
