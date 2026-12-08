import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcServletConnection extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");
        String url = getInitParameter("jdbcurl");
        String user = getInitParameter("user");
        String password = getInitParameter("password");
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try
            {
                Connection con = DriverManager.getConnection(url, user, password);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEE");
                while (rs.next())
                {
                    out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4) + "<br>");
                }
                con.close();
            } catch (SQLException e)
            {
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e)
        {
            throw new RuntimeException(e);
        }

    }
}
