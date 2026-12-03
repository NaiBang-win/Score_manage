package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.dao.UserDAO;
import com.score.model.Course;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/adminAssignCourse")
public class AdminAssignCourseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        String cp = request.getContextPath();
        User admin = (User) request.getSession().getAttribute("loginUser");
        if(admin == null || !"admin".equals(admin.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }

        int courseId;
        int teacherId;
        try {
            courseId = Integer.parseInt(request.getParameter("courseId"));
            teacherId = Integer.parseInt(request.getParameter("teacherId"));
        } catch (Exception e) {
            response.sendRedirect(cp + "/admin/courseList.jsp?msg=error");
            return;
        }

        Course course = new CourseDAO().getCourseById(courseId);
        User teacher = new UserDAO().getUserById(teacherId);
        if(course == null || teacher == null || !"teacher".equals(teacher.getUserType())) {
            response.sendRedirect(cp + "/admin/courseList.jsp?msg=error");
            return;
        }

        boolean sameTeacher = course.getTeacherId() == teacherId;
        int rows = new CourseDAO().updateCourseTeacher(courseId, teacherId);
        response.sendRedirect(cp + "/admin/courseList.jsp?msg=" + ((rows > 0 || sameTeacher) ? "assigned" : "error"));
    }
}
