import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 

public class DynamicServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,
                        HttpServletResponse res)
                        throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<form>");
        out.println("<h2>ENTER YOUR NAME:</h2>");
        out.println("<input type=\"text\" name=\"Name\" id=\"Name\" placeholder=\"Enter your Name\">");
        out.println("<h2>SELECT YOUR SKILLS:</h2>");
        out.println("<input type=\"checkbox\" id=\"val1\" name=\"val11\" value=\"JAVA\">");
        out.println("<label for=\"val1\">JAVA</label><br>");
        out.println("<input type=\"checkbox\" id=\"val2\" name=\"val2\" value=\"HTML\">");
        out.println("<label for=\"val2\">HTML</label><br>");
        out.println("<input type=\"checkbox\" id=\"val3\" name=\"val3\" value=\"CSS\">");
        out.println("<label for=\"val3\">CSS</label><br>");
        out.println("<input type=\"checkbox\" id=\"val4\" name=\"val4\" value=\"PYTHON\">");
        out.println("<label for=\"val4\">PYTHON</label><br>");
        out.println("<input type=\"checkbox\" id=\"val5\" name=\"val5\" value=\"IOT\">");
        out.println("<label for=\"val5\">IOT</label><br>");
        out.println("<input type=\"checkbox\" id=\"val6\" name=\"val6\" value=\"DATA SCIENCE\">");
        out.println("<label for=\"val6\">DATA SCIENCE</label><br>");
        out.println("<input type=\"checkbox\" id=\"val7\" name=\"val7\" value=\"MACHINE LEARNING\">");
        out.println("<label for=\"val7\">MACHINE LEARNING</label><br>");
        out.println("<input type=\"checkbox\" id=\"val8\" name=\"val8\" value=\"REACT\">");
        out.println("<label for=\"val8\">REACT</label><br>");
        out.println("<input type=\"checkbox\" id=\"val9\" name=\"val9\" value=\"Ruby\">");
        out.println("<label for=\"val9\">Ruby</label><br>");
        out.println("<input type=\"checkbox\" id=\"val10\" name=\"val10\" value=\"Angular\">");
        out.println("<label for=\"val10\">Angular</label><br>");
        out.println("<input type=\"submit\" value=\"Submit\">");
        out.println("</form>");
    }
}