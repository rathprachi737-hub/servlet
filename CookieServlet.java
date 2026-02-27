import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CookieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws IOException {

        PrintWriter out = res.getWriter();
        int count=1;
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("count")) {
                    count = Integer.parseInt(cookie.getValue()) + 1;
                    break;
                }
            }
        }

        Cookie countCookie = new Cookie("count", String.valueOf(count));
        res.addCookie(countCookie);

        out.println("number of count visits:"+count);
    }
}