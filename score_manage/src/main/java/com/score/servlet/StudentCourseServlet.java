package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.dao.ScoreDAO;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/studentCourses")
public class StudentCourseServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        String cp = request.getContextPath();
        User student = (User) request.getSession().getAttribute("loginUser");
        if(student == null || !"student".equals(student.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }
        request.setAttribute("courseList", new CourseDAO().getAllCoursesWithTeacher());
        request.setAttribute("selectedCourseIds", new ScoreDAO().getStudentCourseIds(student.getId()));
        request.getRequestDispatcher("/student/courseList.jsp").forward(request, response);
    }
}
