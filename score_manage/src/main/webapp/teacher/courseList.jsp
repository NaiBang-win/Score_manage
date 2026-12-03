<%@ page import="com.score.model.User" %>
<%@ page import="com.score.model.Course" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"teacher".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
    List<Course> courseList = (List<Course>) request.getAttribute("courseList");
    if(courseList == null) courseList = new java.util.ArrayList<Course>();
%>
<html>
<head>
    <title>我的课程</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <span class="navbar-brand">我的课程列表</span>
        <a href="<%= cp %>/teacher/index.jsp" class="btn btn-outline-light btn-sm">返回首页</a>
    </div>
</nav>
<div class="container mt-4">
    <table class="table table-bordered table-striped shadow">
        <tr class="table-primary"><th>课程名</th><th>学期</th><th>操作</th></tr>
        <% for(Course c : courseList) { %>
        <tr>
            <td><%= c.getCourseName() %></td>
            <td><%= c.getTerm() %></td>
            <td><a href="<%= cp %>/scoreManage?courseId=<%= c.getId() %>" class="btn btn-sm btn-primary">成绩管理</a></td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
