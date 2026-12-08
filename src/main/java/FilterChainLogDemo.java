import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.concurrent.Callable;

public class FilterChainLogDemo implements Filter
{
    private FilterConfig config;

    public void init(FilterConfig config) throws ServletException
    {
       this.config=config;
    }
    public void doFilter(ServletRequest req, ServletResponse resp,FilterChain chain) throws ServletException, IOException
    {
        resp.setContentType("txt/html");
        PrintWriter out = resp.getWriter();
        out.println("<h1> This Line added by log Filter before processing of the request</h1>");
        ServletContext context=config.getServletContext();
        HttpServletRequest httpreg=(HttpServletRequest) req;
        context.log("<h1>A REQUEST IS COMIING FROM</h1>"+httpreg.getRemoteHost()+"<h1>FOR URL</h1>"+httpreg.getRequestURL()+"<h1>AT</h1>"+new Date());
        chain.doFilter(req,resp);
        out.println("<h1> This Line added by log Filter after processing of the request</h1>");

    }
    public void destroy()
    {
        config=null;
    }
}
