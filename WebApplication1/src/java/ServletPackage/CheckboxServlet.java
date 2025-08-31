package ServletPackage;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class CheckboxServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get all selected hobbies (multiple values)
        String[] hobbies = request.getParameterValues("hobby");

        out.println("<html><body>");
        out.println("<h2>Your Selected Hobbies</h2>");

        if (hobbies != null) {
            out.println("<ul>");
            for (String hobby : hobbies) {
                out.println("<li>" + hobby + "</li>");
            }
            out.println("</ul>");
        } else {
            out.println("<p>No hobbies selected.</p>");
        }

        out.println("</body></html>");
    }
}
