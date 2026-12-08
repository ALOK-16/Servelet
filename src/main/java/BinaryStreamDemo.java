import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.imageio.IIOException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
@WebServlet("/binarystream")
public class BinaryStreamDemo extends HtmlServlet
{
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("image/jpeg");
        ServletOutputStream sos=resp.getOutputStream();
         String path= req.getServletContext().getRealPath("/Anadearmas.jpg");
        System.out.println("DEBUG: Real path = " + path);
        File f=new File(path);
        FileInputStream fis=new FileInputStream(f);
        byte b[]=new byte[(int)f.length()];
        fis.read(b);
        sos.write(b);
        sos.flush();
        sos.close();
    }
}
