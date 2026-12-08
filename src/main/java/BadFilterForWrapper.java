import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class BadFilterForWrapper implements Filter
{
    public void init(FilterConfig config) throws ServletException
    {

    }
    public void doFilter(ServletRequest req, ServletResponse resp,FilterChain chain) throws ServletException, IOException
    {
WrapperDemo req1=new WrapperDemo((HttpServletRequest)req);
chain.doFilter(req1,resp);
    }
    public void destroy()
    {

    }

}
