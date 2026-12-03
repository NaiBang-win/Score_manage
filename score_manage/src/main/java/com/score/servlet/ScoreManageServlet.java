package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.dao.ScoreDAO;
import com.score.model.Course;
import com.score.model.Score;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/scoreManage")
public class ScoreManageServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        String cp = request.getContextPath();
        User loginTeacher = (User) request.getSession().getAttribute("loginUser");
        if(loginTeacher == null || !"teacher".equals(loginTeacher.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }
        // 修复：参数合法性校验，非法值直接跳回课程列表，不会抛500
        int courseId;
        try {
            courseId = Integer.parseInt(request.getParameter("courseId"));
        } catch (Exception e) {
            response.sendRedirect(cp + "/teacherCourses");
            return;
        }
        CourseDAO courseDAO = new CourseDAO();
        Course course = courseDAO.getCourseById(courseId);
        // 权限校验+空值容错：课程不存在/不是当前老师的，直接跳回首页
        if(course == null || course.getTeacherId() != loginTeacher.getId()) {
            response.sendRedirect(cp + "/teacher/index.jsp");
            return;
        }
        ScoreDAO scoreDAO = new ScoreDAO();
        List<Score> scoreList = scoreDAO.getCourseStudentScores(courseId);
        float courseAvg = 0f;
        for(Score score : scoreList) {
            courseAvg += score.getTotalScore();
        }
        if(!scoreList.isEmpty()) {
            courseAvg = courseAvg / scoreList.size();
        }
        request.setAttribute("course", course);
        request.setAttribute("scoreList", scoreList);
        request.setAttribute("courseAvg", courseAvg);
        request.getRequestDispatcher("/teacher/scoreList.jsp").forward(request, response);
    }
}
