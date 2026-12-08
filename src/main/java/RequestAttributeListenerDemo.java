import jakarta.servlet.ServletRequestAttributeEvent;
import jakarta.servlet.ServletRequestAttributeListener;

public class RequestAttributeListenerDemo implements ServletRequestAttributeListener
{
    public void attributeAdded(ServletRequestAttributeEvent e)
    {
        System.out.println(e.getName()+".......Attribute Added");
    }
    public void attributeRemoved(ServletRequestAttributeEvent e)
    {
        System.out.println(e.getName()+".......Attribute Removed");
    }
    public void attributeReplaced(ServletRequestAttributeEvent e)
    {
        System.out.println(e.getName()+".......Attribute Replaced");
    }

}
