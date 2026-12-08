import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

public class HttpSessionListenerDemo implements HttpSessionListener
{
    static int count=0;
    public void sessionCreated(HttpSessionEvent e)
    {
        count++;
        System.out.println("NEW SESSION CREATED WITH ID :"+e.getSession().getId());

    }
    public void sessionDestroyed(HttpSessionEvent e)
    {
       count--;
        System.out.println("AN EXISTING SESSION DESTROYED WITH ID: "+e.getSession().getId());
    }
}
