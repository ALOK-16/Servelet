import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;

public class ContextListenerDemo1 implements ServletRequestListener
{
    public static int count=0;
    public void requestInitialized(ServletRequestEvent e)
    {
        count++;
    }
    public void requestDestroyed(ServletRequestEvent e)
    {

    }
}
