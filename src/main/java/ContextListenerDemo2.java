import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.ServletRequestListener;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;

public class ContextListenerDemo2 implements ServletContextListener
{
    public void contextInitialized(ServletContextEvent e)
    {
        try
        {
            String path = e.getServletContext().getRealPath("abc.txt");
            BufferedReader br = new BufferedReader(new FileReader(path));
            String s = br.readLine();
            if (s != null)
            {
                int c = Integer.parseInt(s);
                ContextListenerDemo1.count = c;
            }
        }
        catch (Exception e1)
        {

        }

    }
    public void contextDestroyed(ServletContextEvent e)
    {
        try
        {

            String path = e.getServletContext().getRealPath("abc.txt");
            PrintWriter out = new PrintWriter(path);
            out.println(ContextListenerDemo1.count);
            out.flush();
        }
        catch (Exception e1)
        {

        }
    }

}
