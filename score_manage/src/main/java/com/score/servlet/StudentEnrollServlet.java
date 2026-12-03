package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.dao.ScoreDAO;
import com.score.model.Course;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/studentEnroll")
public class StudentEnrollServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        String cp = request.getContextPath();
        User student = (User) request.getSession().getAttribute("loginUser");
        if(student == null || !"student".equals(student.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }

        int courseId;
        try {
            courseId = Integer.parseInt(request.getParameter("courseId"));
        } catch (Exception e) {
            response.sendRedirect(cp + "/studentCourses?msg=notfound");
            return;
        }
        Course course = new CourseDAO().getCourseById(courseId);
        if(course == null) {
            response.sendRedirect(cp + "/studentCourses?msg=notfound");
            return;
        }

        ScoreDAO scoreDAO = new ScoreDAO();
        String msg;
        if(scoreDAO.existsScore(student.getId(), courseId)) {
            msg = "already";
        } else if(scoreDAO.addScore(student.getId(), courseId) > 0) {
            msg = "enrolled";
        } else {
            msg = "failed";
        }
        response.sendRedirect(cp + "/studentCourses?msg=" + msg);
    }
}
