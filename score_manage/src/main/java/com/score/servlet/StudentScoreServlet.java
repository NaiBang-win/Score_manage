package com.score.servlet;
import com.score.dao.ScoreDAO;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/myScores")
public class StudentScoreServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        User loginStudent = (User) request.getSession().getAttribute("loginUser");
        if(loginStudent == null || !"student".equals(loginStudent.getUserType())) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.setAttribute("scoreList", new ScoreDAO().getStudentAllScores(loginStudent.getId()));
        // 修正：转发到student文件夹下的myScore.jsp
        request.getRequestDispatcher("/student/myScore.jsp").forward(request, response);
    }
}
