import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;

import java.util.Date;

public class RequestListenerDemo implements ServletRequestListener
{
    public static int count = 0;

    public void requestInitialized(ServletRequestEvent e)
    {
        count++;
        System.out.println("REQUEST OBJECT CREATED AT :" + new java.util.Date());
        System.out.println("THE HIT-COUNT FOR THIS WEB APPLICATION IS :" + count);

    }

    public void requestDestroyed(ServletRequestEvent e)
    {
        System.out.println("REQUEST OBJECT DESTROYED AT :"+new java.util.Date());
    }
}

