<%@ page import="com.score.model.User" %>
<%@ page import="com.score.model.Score" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"student".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
    List<Score> scoreList = (List<Score>) request.getAttribute("scoreList");
    if(scoreList == null) scoreList = new java.util.ArrayList<Score>();
%>
<html>
<head>
    <title>我的成绩</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <span class="navbar-brand">我的成绩</span>
        <a href="<%= cp %>/student/index.jsp" class="btn btn-outline-light btn-sm">返回首页</a>
    </div>
</nav>
<div class="container mt-4">
    <% if(scoreList.isEmpty()) { %>
        <div class="alert alert-info">你还没有选择课程。</div>
        <a href="<%= cp %>/studentCourses" class="btn btn-primary">去选课</a>
    <% } else { %>
    <table class="table table-bordered table-striped shadow">
        <tr class="table-primary"><th>课程名</th><th>平时分</th><th>期末分</th><th>总评</th></tr>
        <% for(Score sc : scoreList) { %>
        <tr>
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
    <% } %>
</div>
</body>
</html>
