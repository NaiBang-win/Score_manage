package com.score.servlet;
import com.score.dao.UserDAO;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/studentRegister")
public class StudentRegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, javax.servlet.ServletException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String realName = request.getParameter("realName");
        String password = request.getParameter("password");
        username = username == null ? "" : username.trim();
        realName = realName == null ? "" : realName.trim();
        password = password == null ? "" : password.trim();

        UserDAO userDAO = new UserDAO();
        String msg;
        if(username.isEmpty() || realName.isEmpty() || password.isEmpty()) {
            msg = "账号、姓名和密码都不能为空！";
        } else if(userDAO.checkUsernameExists(username)) {
            msg = "该账号已存在！";
        } else if(userDAO.addUser(username, password, realName, "student") > 0) {
            msg = "学生注册成功！请返回登录页登录。";
        } else {
            msg = "注册失败，请稍后重试！";
        }
        request.setAttribute("regMsg", msg);
        request.getRequestDispatcher("student_register.jsp").forward(request, response);
    }
}
