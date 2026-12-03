<%@ page import="com.score.model.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"student".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>学生首页</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <span class="navbar-brand">学生成绩管理系统</span>
        <div>
            <span class="text-white me-3">欢迎：<%= loginUser.getRealName() %></span>
            <!-- 修正：退出登录链接加../前缀 -->
            <a href="../logout" class="btn btn-outline-light btn-sm">退出登录</a>
        </div>
    </div>
</nav>
<div class="container mt-4">
    <div class="card shadow">
        <div class="card-body">
            <a href="../studentCourses" class="btn btn-success w-100 mb-2">选择课程</a>
            <a href="../myScores" class="btn btn-primary w-100">查看我的成绩</a>
        </div>
    </div>
</div>
</body>
</html>
