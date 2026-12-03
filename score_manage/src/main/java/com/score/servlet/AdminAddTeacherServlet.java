package com.score.servlet;
import com.score.dao.UserDAO;
import com.score.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/adminAddTeacher")
public class AdminAddTeacherServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        request.setCharacterEncoding("UTF-8");
        String cp = request.getContextPath();
        User admin = (User) request.getSession().getAttribute("loginUser");
        if(admin == null || !"admin".equals(admin.getUserType())) {
            response.sendRedirect(cp + "/login.jsp");
            return;
        }

        String username = request.getParameter("username");
        String realName = request.getParameter("realName");
        String password = request.getParameter("password");
        username = username == null ? "" : username.trim();
        realName = realName == null ? "" : realName.trim();
        password = password == null ? "" : password.trim();

        UserDAO userDAO = new UserDAO();
        String msg;
        if(username.isEmpty() || realName.isEmpty() || password.isEmpty()) {
            msg = "账号、姓名和初始密码都不能为空！";
        } else if(userDAO.checkUsernameExists(username)) {
            msg = "该账号已存在！";
        } else if(userDAO.addUser(username, password, realName, "teacher") > 0) {
            msg = "教师账号创建成功！";
        } else {
            msg = "教师账号创建失败，请稍后重试！";
        }
        request.setAttribute("msg", msg);
        request.getRequestDispatcher("/admin/addTeacher.jsp").forward(request, response);
    }
}
