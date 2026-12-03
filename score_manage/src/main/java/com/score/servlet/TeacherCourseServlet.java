package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/teacherCourses")
public class TeacherCourseServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        User loginTeacher = (User) request.getSession().getAttribute("loginUser");
        if(loginTeacher == null || !"teacher".equals(loginTeacher.getUserType())) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.setAttribute("courseList", new CourseDAO().getTeacherCourses(loginTeacher.getId()));
        // 修正：转发路径写绝对路径，明确指向teacher文件夹下的JSP
        request.getRequestDispatcher("/teacher/courseList.jsp").forward(request, response);
    }
}
