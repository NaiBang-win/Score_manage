package com.score.servlet;
import com.score.dao.UserDAO;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        User loginUser = new UserDAO().login(username, password);
        if(loginUser == null) {
            request.setAttribute("errorMsg", "用户名或密码错误！");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            request.getSession().setAttribute("loginUser", loginUser);
            if("admin".equals(loginUser.getUserType())) {
                response.sendRedirect("admin/index.jsp");
            } else if("teacher".equals(loginUser.getUserType())) {
                response.sendRedirect("teacher/index.jsp");
            } else {
                response.sendRedirect("student/index.jsp");
            }
        }
    }
}
