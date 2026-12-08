import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

public class WrapperDemo extends HttpServletRequestWrapper {

    public WrapperDemo(HttpServletRequest request)
    {
        super(request);
    }
    public String getParameter(String word) {
        String word1 = super.getParameter(word);
        if (word1.equalsIgnoreCase("java") | word1.equalsIgnoreCase("servlet") | word1.equalsIgnoreCase("jadb") | word1.equalsIgnoreCase("jsp") | word1.equalsIgnoreCase("spring") | word1.equalsIgnoreCase("spring boot"))
            return ("JUST GO AND SLEEP !!");
         else
        return word1;
    }
}
