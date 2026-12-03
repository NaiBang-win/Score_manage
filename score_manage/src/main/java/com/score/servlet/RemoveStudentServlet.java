package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.dao.ScoreDAO;
import com.score.model.Course;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/removeStudent")
public class RemoveStudentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String cp = request.getContextPath();
        User teacher = (User) request.getSession().getAttribute("loginUser");
        if(teacher == null || !"teacher".equals(teacher.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }

        int courseId;
        int studentId;
        try {
            courseId = Integer.parseInt(request.getParameter("courseId"));
            studentId = Integer.parseInt(request.getParameter("studentId"));
        } catch (Exception e) {
            response.sendRedirect(cp + "/teacherCourses");
            return;
        }

        Course course = new CourseDAO().getCourseById(courseId);
        if(course == null || course.getTeacherId() != teacher.getId()) {
            response.sendRedirect(cp + "/teacher/index.jsp");
            return;
        }

        int rows = new ScoreDAO().removeStudentFromCourse(studentId, courseId);
        response.sendRedirect(cp + "/scoreManage?courseId=" + courseId + "&msg=" + (rows > 0 ? "removed" : "removeFailed"));
    }
}
