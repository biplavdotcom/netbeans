package WebAppLabwork;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet(name = "EditStudentServlet", urlPatterns = {"/students/edit"})
public class EditStudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Student s = dao.getById(id);
        req.setAttribute("student", s);
        req.getRequestDispatcher("/edit.html").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Student s = new Student(
                Integer.parseInt(req.getParameter("id")),
                req.getParameter("name"),
                req.getParameter("email"),
                req.getParameter("gender"),
                req.getParameter("course")
        );
        dao.update(s);
        resp.sendRedirect(req.getContextPath() + "/students/list");
    }
}
