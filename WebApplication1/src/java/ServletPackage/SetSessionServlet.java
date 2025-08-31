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
public class SetSessionServlet extends HttpServlet {
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    String username = request.getParameter("username");

    // 1. Get or create the session
    HttpSession session = request.getSession();

    // 2. Store data in session
    session.setAttribute("username", username);

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    out.println("<h3>Session created. Hello, " + username + "!</h3>");
    out.println("<a href='ReadSessionServlet'>Go to next page</a>");
  }
}

