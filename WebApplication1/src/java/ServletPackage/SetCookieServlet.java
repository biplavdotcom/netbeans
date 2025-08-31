package ServletPackage;


import jakarta.servlet.http.Cookie;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;


public class SetCookieServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get username from form
        String username = request.getParameter("username");

        // Create cookie
        Cookie userCookie = new Cookie("username", username);
        userCookie.setMaxAge(60 * 60 * 24); // 1 day
        userCookie.setPath("/");

        // Add cookie to response
        response.addCookie(userCookie);

        // Send response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h3>Cookie has been set for username: " + username + "</h3>");
        out.println("<a href='ReadCookieServlet'>Read Cookie</a>");
    }
}
