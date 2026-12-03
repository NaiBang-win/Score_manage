<%@ page import="com.score.model.User" %>
<%@ page import="com.score.dao.CourseDAO" %>
<%@ page import="com.score.model.Score" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"teacher".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    CourseDAO courseDAO = new CourseDAO();
    int courseCount = courseDAO.getCourseCount(loginUser.getId());
    float[] stats = courseDAO.getCourseStats(loginUser.getId());
    List<Score> allScores = courseDAO.getAllTeacherScores(loginUser.getId());
%>
<html>
<head>
    <title>教师首页</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <span class="navbar-brand">学生成绩管理系统</span>
        <div>
            <span class="text-white me-3">欢迎：<%= loginUser.getRealName() %></span>
            <a href="../logout" class="btn btn-outline-light btn-sm">退出登录</a>
        </div>
    </div>
</nav>
<div class="container mt-4">
    <div class="mb-3">
        <a href="../teacherCourses" class="btn btn-primary">课程管理</a>
    </div>
    <div class="row g-3 mb-4">
        <div class="col-md-4"><div class="card text-center border-primary"><div class="card-body"><h3 class="text-primary"><%= courseCount %></h3><p>教授课程</p></div></div></div>
        <div class="col-md-4"><div class="card text-center border-success"><div class="card-body"><h3 class="text-success"><%= (int)stats[0] %></h3><p>成绩个数</p></div></div></div>
        <div class="col-md-4"><div class="card text-center border-danger"><div class="card-body"><h3 class="text-danger"><%= (int)stats[1] %></h3><p>不及格次数</p></div></div></div>
    </div>

    <%-- 首页直接显示学生成绩总表，不用点进去看 --%>
    <div class="card shadow">
        <div class="card-header bg-light"><h5>学生成绩总览</h5></div>
        <div class="card-body">
            <table class="table table-bordered table-striped">
                <tr class="table-primary">
                    <th>学号</th><th>姓名</th><th>课程</th><th>平时分</th><th>期末分</th><th>总评</th>
                </tr>
                <% for(Score sc : allScores) { %>
                <tr>
                    <td><%= sc.getStudentNo() %></td>
                    <td><%= sc.getStudentName() %></td>
                    <td><%= sc.getCourseName() %></td>
                    <td><%= sc.getDailyScore() %></td>
                    <td><%= sc.getFinalScore() %></td>
                    <td>
                        <% String color = sc.getTotalScore()<60 ? "text-danger" : (sc.getTotalScore()>=90 ? "text-success" : ""); %>
                        <span class="<%= color %>"><%= String.format("%.1f", sc.getTotalScore()) %></span>
                    </td>
                </tr>
                <% } %>
            </table>
        </div>
    </div>
</div>
</body>
</html>
