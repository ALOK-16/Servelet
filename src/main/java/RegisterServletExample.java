import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

@WebServlet("/keep")
public class RegisterServletExample extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String username = req.getParameter("uname");
        String usercontact = req.getParameter("ucontact");
        String[] service = req.getParameterValues("course");

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Registration Details</title>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap' rel='stylesheet'>");
        out.println("<style>");
        out.println("body { background: linear-gradient(135deg, #008b8b, #20b2aa); color: #fff5e1; font-family: 'Roboto', sans-serif; display:flex; flex-direction:column; align-items:center; min-height:100vh; }");
        out.println("h1, h2 { text-align: center; text-shadow: 2px 2px 5px rgba(0,0,0,0.3); }");
        out.println(".container { background-color: rgba(255,255,255,0.1); padding: 30px; border-radius: 15px; box-shadow: 0 8px 25px rgba(0,0,0,0.3); width: 400px; margin-top:20px; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }");
        out.println("td, th { padding: 10px; border: 1px solid #f5deb3; text-align: center; }");
        out.println("ul { list-style-type: square; padding-left: 20px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Registration Successful!</h1>");
        out.println("<table>");
        out.println("<tr><th>Username</th><th>Contact</th></tr>");
        out.println("<tr><td>" + username + "</td><td>" + usercontact + "</td></tr>");
        out.println("</table>");

        out.println("<h2>Selected Courses</h2>");
        out.println("<ul>");
        if (service != null) {
            for (String s : service) {
                out.println("<li>" + s + "</li>");
            }
        } else {
            out.println("<li>No course selected</li>");
        }
        out.println("</ul>");
        out.println("</div>");
        out.println("</body></html>");
        Enumeration<String> e=req.getParameterNames();
        while ( e.hasMoreElements())
        {
            //get each request parameter name
           String paraname=(String) e.nextElement();
           //get each parameter value
            String paravalue=req.getParameter(paraname);
            out.println("PARAMETER NAME:"+paraname);
            out.println("PARAMETER VALUE:"+paravalue);
        }
        String S[]=req.getParameterValues("course");
        for (int i=0;i<S.length;i++)
        {
            out.println(S[i]);
        }
        long modifiedSince = req.getDateHeader("If-Modified-Since");
        out.println("If-Modified-Since: " + modifiedSince);
        out.println("Readable Date: " + new java.util.Date(modifiedSince));
    }

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body bgcolor='#008b8b' text='#f5deb3'>");
        out.println("<h1 style='text-align:center;'>Please submit the registration form.</h1>");
        out.println("</body></html>");
    }
}
