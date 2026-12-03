package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.dao.UserDAO;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/adminAddCourse")
public class AdminAddCourseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        request.setCharacterEncoding("UTF-8");
        String cp = request.getContextPath();
        User admin = (User) request.getSession().getAttribute("loginUser");
        if(admin == null || !"admin".equals(admin.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }

        String courseName = request.getParameter("courseName");
        String term = request.getParameter("term");
        courseName = courseName == null ? "" : courseName.trim();
        term = term == null ? "" : term.trim();

        int teacherId;
        try {
            teacherId = Integer.parseInt(request.getParameter("teacherId"));
        } catch (Exception e) {
            teacherId = -1;
        }

        String msg;
        User teacher = teacherId > 0 ? new UserDAO().getUserById(teacherId) : null;
        if(courseName.isEmpty() || term.isEmpty()) {
            msg = "课程名和学期不能为空！";
        } else if(teacher == null || !"teacher".equals(teacher.getUserType())) {
            msg = "请选择有效的授课老师！";
        } else if(new CourseDAO().addCourse(courseName, term, teacherId) > 0) {
            msg = "课程添加成功！";
        } else {
            msg = "课程添加失败，请稍后重试！";
        }
        request.setAttribute("msg", msg);
        request.getRequestDispatcher("/admin/addCourse.jsp").forward(request, response);
    }
}
