package com.score.servlet;
import com.score.dao.CourseDAO;
import com.score.dao.ScoreDAO;
import com.score.model.Course;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet("/saveScore")
public class SaveScoreServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        String cp = request.getContextPath();
        User loginTeacher = (User) request.getSession().getAttribute("loginUser");
        if(loginTeacher == null || !"teacher".equals(loginTeacher.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }
        int courseId;
        try {
            courseId = Integer.parseInt(request.getParameter("courseId"));
        } catch (Exception e) {
            response.sendRedirect(cp + "/teacherCourses");
            return;
        }
        // 越权校验：只能保存自己教的课程
        Course course = new CourseDAO().getCourseById(courseId);
        if(course == null || course.getTeacherId() != loginTeacher.getId()) {
            response.sendRedirect(cp + "/teacher/index.jsp");
            return;
        }

        Map<Integer, float[]> updates = new LinkedHashMap<Integer, float[]>();
        // 先校验所有参数，避免保存一半才报错
        for(Map.Entry<String,String[]> entry : request.getParameterMap().entrySet()) {
            String key = entry.getKey();
            if(!key.startsWith("scoreId_")) continue;
            String idStr = key.substring("scoreId_".length());
            int scoreId;
            float daily;
            float finalScore;
            try {
                scoreId = Integer.parseInt(idStr);
                daily = Float.parseFloat(request.getParameter("dailyScore_" + idStr));
                finalScore = Float.parseFloat(request.getParameter("finalScore_" + idStr));
            } catch (Exception e) {
                response.sendRedirect(cp + "/scoreManage?courseId=" + courseId + "&msg=invalid");
                return;
            }
            if(!Float.isFinite(daily) || !Float.isFinite(finalScore)
                    || daily < 0 || daily > 100 || finalScore < 0 || finalScore > 100) {
                response.sendRedirect(cp + "/scoreManage?courseId=" + courseId + "&msg=invalid");
                return;
            }
            updates.put(scoreId, new float[]{daily, finalScore});
        }

        ScoreDAO scoreDAO = new ScoreDAO();
        boolean denied = false;
        for(Map.Entry<Integer, float[]> entry : updates.entrySet()) {
            int rows = scoreDAO.updateScore(entry.getKey(), courseId, entry.getValue()[0], entry.getValue()[1]);
            if(rows == 0) {
                denied = true;
            }
        }
        if(denied) {
            response.sendRedirect(cp + "/scoreManage?courseId=" + courseId + "&msg=denied");
        } else {
            response.sendRedirect(cp + "/scoreManage?courseId=" + courseId + "&msg=saved");
        }
    }
}
