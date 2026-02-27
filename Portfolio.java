import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Portfolio extends HttpServlet {

    protected void doGet(HttpServletRequest req,
            HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><head><title>My Portfolio</title></head><body>");

        out.println("<h1>Welcome to My Portfolio</h1>");

        out.println("<h2>About Me</h2>");
        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr>");
        out.println("<td>");
        out.println("<b>Name: Swagatika rath</b>");
        out.println("<p>I am a passionate software developer with a strong background in Java, web development, and data science.</p>");
        out.println("</td>");
        out.println("<td><img src='photo.jpg' width='150' height='150' alt='My Photo'></td>");
        out.println("</tr>");
        out.println("</table>");

        out.println("<h2>Skills</h2>");
        out.println("<ul>");
        out.println("<li>Java</li>");
        out.println("<li>HTML</li>");
        out.println("<li>CSS</li>");
        out.println("<li>Python</li>");
        out.println("</ul>");

        out.println("<h2>Projects</h2>");
        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>Project Name</th>");
        out.println("<th>Description</th>");
        out.println("<th>Technology Used</th>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>To Do List App</td>");
        out.println("<td>Web app to manage tasks with reminders and categorization.</td>");
        out.println("<td>HTML, CSS, JavaScript</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Campus Event Hub</td>");
        out.println("<td>Platform to explore and register for campus events.</td>");
        out.println("<td>HTML, CSS, JavaScript</td>");
        out.println("</tr>");

        out.println("</table>");
        out.println("<h2>Contact Us</h2>");
        out.println("<form method='post'>");

        out.println("Name: <input type='text' name='name'><br><br>");
        out.println("Email: <input type='email' name='email'><br><br>");
        out.println("Message:<br>");
        out.println("<textarea name='message' rows='5' cols='30'></textarea><br><br>");

        out.println("<input type='submit' value='Send'>");
        out.println("</form>");

        out.println("</body></html>");
    }
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String message = req.getParameter("message");

        out.println("<html><body>");
        out.println("<h2>Thank You for Contacting Me!</h2>");
        out.println("<p><b>Name:</b> " + name + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<p><b>Message:</b> " + message + "</p>");
        out.println("<a href='Portfolio'>Go Back</a>");
        out.println("</body></html>");
    }
}