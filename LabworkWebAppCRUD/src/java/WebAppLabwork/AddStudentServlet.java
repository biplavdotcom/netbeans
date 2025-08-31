package WebAppLabwork;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet(name = "AddStudentServlet", urlPatterns = {"/students/add"})
public class AddStudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/add.html");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Student s = new Student(
                req.getParameter("name"),
                req.getParameter("email"),
                req.getParameter("gender"),
                req.getParameter("course")
        );
        dao.insert(s);
        resp.sendRedirect(req.getContextPath() + "/students/list");
    }
}
