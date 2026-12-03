<%@ page import="com.score.model.User" %>
<%@ page import="com.score.model.Course" %>
<%@ page import="com.score.dao.UserDAO" %>
<%@ page import="com.score.dao.CourseDAO" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"admin".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
    List<Course> courseList = new CourseDAO().getAllCoursesWithTeacher();
    List<User> teacherList = new UserDAO().getTeachers();
    String msg = request.getParameter("msg");
%>
<html>
<head>
    <title>课程分配</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">课程分配</span>
        <a href="<%= cp %>/admin/index.jsp" class="btn btn-outline-light btn-sm">返回后台</a>
    </div>
</nav>
<div class="container mt-4">
    <% if("assigned".equals(msg)) { %>
        <div class="alert alert-success">授课老师已更新！</div>
    <% } else if("error".equals(msg)) { %>
        <div class="alert alert-danger">分配失败，请检查课程和老师。</div>
    <% } %>
    <% if(teacherList.isEmpty()) { %>
        <div class="alert alert-warning">还没有教师账号，请先添加教师。</div>
    <% } %>
    <table class="table table-bordered table-striped shadow bg-white">
        <tr class="table-primary"><th>课程名</th><th>学期</th><th>当前老师</th><th>分配老师</th></tr>
        <% for(Course c : courseList) { %>
        <tr>
            <td><%= c.getCourseName() %></td>
            <td><%= c.getTerm() %></td>
            <td><%= c.getTeacherName() %></td>
            <td>
                <form action="<%= cp %>/adminAssignCourse" method="post" class="d-flex gap-2">
                    <input type="hidden" name="courseId" value="<%= c.getId() %>">
                    <select name="teacherId" class="form-select" required>
                        <% for(User teacher : teacherList) { %>
                        <option value="<%= teacher.getId() %>" <%= teacher.getId()==c.getTeacherId() ? "selected" : "" %>>
                            <%= teacher.getRealName() %>（<%= teacher.getUsername() %>）
                        </option>
                        <% } %>
                    </select>
                    <button class="btn btn-primary">保存</button>
                </form>
            </td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
