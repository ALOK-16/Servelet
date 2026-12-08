import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/excel")
public  class ExcelServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        resp.setContentType("application/vnd.ms-excel");
        out.println("<h1><table border=1>");
        out.println("<tr><th>NAME</th><th>RANK</th></tr>");
        out.println("<tr><td>SUNNY</td><td>1</td></tr>");
        out.println("<tr><td>MALLIKA</td><td>2</td></tr>");
        out.println("<tr><td>VEENA</td><td>3</td></tr>");
        out.println("<tr><td>MALLIKA ARORA</td><td>4</td></tr></h1>");
        out.println("</table>");
    }
}