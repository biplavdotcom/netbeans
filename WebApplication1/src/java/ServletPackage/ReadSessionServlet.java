/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ServletPackage;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author sundippahimlimbu
 */
public class ReadSessionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    // 1. Get the session, but don't create if it doesn't exist
    HttpSession session = request.getSession(false);

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    if (session != null) {
      String username = (String) session.getAttribute("username");

      if (username != null) {
        out.println("<h3>Welcome back, " + username + "!</h3>");
//        out.println("<form action='LogoutsessionServlet' method='get'>");
//        out.println("<input type='submit' value='Logout' />");
        out.println("</form>");
      } 
      else {
        out.println("<h3>No username found in session.</h3>");
      }
    } else {
      out.println("<h3>No session found. Please login again.</h3>");
    }
  }
}