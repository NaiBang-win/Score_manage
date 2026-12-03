<%@ page import="com.score.model.User" %>
<%@ page import="com.score.dao.UserDAO" %>
<%@ page import="com.score.dao.CourseDAO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"admin".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
    int teacherCount = new UserDAO().getTeachers().size();
    int courseCount = new CourseDAO().getAllCoursesWithTeacher().size();
%>
<html>
<head>
    <title>管理员后台</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">成绩管理系统 - 管理员后台</span>
        <div>
            <span class="text-white me-3">欢迎：<%= loginUser.getRealName() %></span>
            <a href="<%= cp %>/logout" class="btn btn-outline-light btn-sm">退出登录</a>
        </div>
    </div>
</nav>
<div class="container mt-4">
    <div class="row g-3 mb-4">
        <div class="col-md-6"><div class="card text-center border-primary"><div class="card-body"><h3 class="text-primary"><%= teacherCount %></h3><p>教师数量</p></div></div></div>
        <div class="col-md-6"><div class="card text-center border-success"><div class="card-body"><h3 class="text-success"><%= courseCount %></h3><p>课程数量</p></div></div></div>
    </div>
    <div class="row g-3">
        <div class="col-md-4"><a href="addTeacher.jsp" class="btn btn-primary w-100 py-3">添加教师</a></div>
        <div class="col-md-4"><a href="addCourse.jsp" class="btn btn-success w-100 py-3">添加课程</a></div>
        <div class="col-md-4"><a href="courseList.jsp" class="btn btn-warning w-100 py-3">课程分配</a></div>
    </div>
    <div class="alert alert-info mt-4">学生账号由学生在登录页自行注册，管理员不需要创建学生账号。</div>
</div>
</body>
</html>
