import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

@WebServlet("/head")
public class ReqHeaderExample extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        out.println("<h1>REQUEST HEADER INFORMATION</h1>");
        out.println("<table border=2><tr><th>HEADER NAME</th><th>HEADER VALUE</th></tr>");
        Enumeration e = req.getHeaderNames();
        while (e.hasMoreElements()) {
            String hname = (String) e.nextElement();
            String hvalue = req.getHeader(hname);
            out.println("<tr><td>" + hname + "</td><td>" + hvalue + "</td></tr>");
        }
        out.println("-----------------------------------------------------");
        // Enumeration e1=req.getHeaders("accept");
        // while (e1.hasMoreElements())
        // {
        //   out.println(e1);
        // }
        Enumeration e1 = req.getHeaders("accept");
        while (e1.hasMoreElements()) {

            out.println("Accept:" + e1.nextElement());
        }
        Enumeration e2 = req.getHeaders("accept-encoding");
        while (e2.hasMoreElements()) {

            out.println("Accept:" + e2.nextElement());
        }
        Enumeration e3 = req.getHeaders("accept-language");
        while (e3.hasMoreElements()) {

            out.println("Accept:" + e3.nextElement());
        }
        Enumeration e4 = req.getHeaders("user-agent");
        while (e4.hasMoreElements()) {

            out.println("Accept:" + e4.nextElement());
        }
        Enumeration e5 = req.getHeaders("cookie");
        while (e5.hasMoreElements()) {

            out.println("Accept:" + e5.nextElement());
        }
        out.println("-----------------------------------------------------");
        String geth = req.getHeader("accept");
        out.println(geth);
        String geth1 = req.getHeader("accept-encoding");
        out.println(geth1);
        String geth2 = req.getHeader("accept-language");
        out.println(geth2);
        String geth3 = req.getHeader("user-agent");
        out.println(geth3);
        String geth4 = req.getHeader("cookie");
        out.println(geth4);
        out.println("-----------------------------------------------------");
        int length = req.getIntHeader("Content-Length");
        out.println("Content-Length: " + length);
        out.println("-----------------------------------------------------");
        long modifiedSince = req.getDateHeader("If-Modified-Since");
        out.println("If-Modified-Since: " + modifiedSince);
        out.println("Readable Date: " + new java.util.Date(modifiedSince));
        out.println("-----------------------------------------------------");
        Cookie C[] = req.getCookies();
        out.println(C);
        out.println("</table></body></html>");
    }
}
