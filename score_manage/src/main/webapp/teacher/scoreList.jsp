<%@ page import="com.score.model.User" %>
<%@ page import="com.score.model.Course" %>
<%@ page import="com.score.model.Score" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"teacher".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
    Course course = (Course) request.getAttribute("course");
    if(course == null) {
        response.sendRedirect(cp + "/teacherCourses");
        return;
    }
    List<Score> scoreList = (List<Score>) request.getAttribute("scoreList");
    if(scoreList == null) scoreList = new java.util.ArrayList<Score>();
    Float courseAvg = (Float) request.getAttribute("courseAvg");
    if(courseAvg == null) courseAvg = 0f;
    String msg = request.getParameter("msg");
%>
<html>
<head>
    <title><%= course.getCourseName() %>-成绩管理</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <span class="navbar-brand"><%= course.getCourseName() %> 成绩管理</span>
        <a href="<%= cp %>/teacherCourses" class="btn btn-outline-light btn-sm">返回课程列表</a>
    </div>
</nav>
<div class="container mt-4">
    <% if("saved".equals(msg)) { %>
        <div class="alert alert-success">成绩保存成功！</div>
    <% } else if("invalid".equals(msg)) { %>
        <div class="alert alert-danger">保存失败：分数必须是 0-100 之间的数字。</div>
    <% } else if("denied".equals(msg)) { %>
        <div class="alert alert-danger">保存失败：没有权限修改该课程的成绩。</div>
    <% } else if("removed".equals(msg)) { %>
        <div class="alert alert-success">学生已从本课程移除。</div>
    <% } else if("removeFailed".equals(msg)) { %>
        <div class="alert alert-danger">移除失败，请稍后重试。</div>
    <% } %>
    <div class="alert alert-info">
        本课程平均分：
        <% if(scoreList.isEmpty()) { %>
            暂无成绩
        <% } else { %>
            <%= String.format("%.1f", courseAvg) %>
        <% } %>
    </div>
    <form action="<%= cp %>/saveScore" method="post">
        <input type="hidden" name="courseId" value="<%= course.getId() %>">
        <table class="table table-bordered table-striped shadow">
            <tr class="table-primary">
                <th>学号</th><th>姓名</th><th>平时分</th><th>期末分</th><th>总评</th><th>操作</th>
            </tr>
            <% for(Score sc : scoreList) { %>
            <tr>
                <td><%= sc.getStudentNo() %></td>
                <td><%= sc.getStudentName() %></td>
                <td><input type="number" step="0.5" name="dailyScore_<%= sc.getId() %>" value="<%= sc.getDailyScore() %>" class="form-control"></td>
                <td><input type="number" step="0.5" name="finalScore_<%= sc.getId() %>" value="<%= sc.getFinalScore() %>" class="form-control"></td>
                <td>
                    <% String color = sc.getTotalScore()<60 ? "text-danger" : (sc.getTotalScore()>=90 ? "text-success" : ""); %>
                    <span class="<%= color %>"><%= String.format("%.1f", sc.getTotalScore()) %></span>
                </td>
                <td>
                    <a href="<%= cp %>/removeStudent?courseId=<%= course.getId() %>&studentId=<%= sc.getStudentId() %>"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('确定从本课程移除该学生？');">移除</a>
                </td>
                <input type="hidden" name="scoreId_<%= sc.getId() %>" value="<%= sc.getId() %>">
            </tr>
            <% } %>
        </table>
        <button class="btn btn-primary w-100">保存所有修改</button>
    </form>
</div>
</body>
</html>
