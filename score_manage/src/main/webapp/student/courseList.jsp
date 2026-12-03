<%@ page import="com.score.model.User" %>
<%@ page import="com.score.model.Course" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"student".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
    List<Course> courseList = (List<Course>) request.getAttribute("courseList");
    if(courseList == null) courseList = new java.util.ArrayList<Course>();
    List<Integer> selectedCourseIds = (List<Integer>) request.getAttribute("selectedCourseIds");
    if(selectedCourseIds == null) selectedCourseIds = new java.util.ArrayList<Integer>();
    String msg = request.getParameter("msg");
%>
<html>
<head>
    <title>选择课程</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <span class="navbar-brand">选择课程</span>
        <div>
            <a href="<%= cp %>/myScores" class="btn btn-outline-light btn-sm me-2">我的成绩</a>
            <a href="<%= cp %>/student/index.jsp" class="btn btn-outline-light btn-sm">返回首页</a>
        </div>
    </div>
</nav>
<div class="container mt-4">
    <% if("enrolled".equals(msg)) { %>
        <div class="alert alert-success">选课成功！</div>
    <% } else if("already".equals(msg)) { %>
        <div class="alert alert-warning">你已经选过这门课程。</div>
    <% } else if("failed".equals(msg)) { %>
        <div class="alert alert-danger">选课失败，请稍后重试。</div>
    <% } else if("notfound".equals(msg)) { %>
        <div class="alert alert-danger">课程不存在。</div>
    <% } %>
    <% if(courseList.isEmpty()) { %>
        <div class="alert alert-info">暂时没有可选择的课程。</div>
    <% } else { %>
    <table class="table table-bordered table-striped shadow bg-white">
        <tr class="table-primary"><th>课程名</th><th>学期</th><th>任课老师</th><th>操作</th></tr>
        <% for(Course c : courseList) { %>
        <tr>
            <td><%= c.getCourseName() %></td>
            <td><%= c.getTerm() %></td>
            <td><%= c.getTeacherName() %></td>
            <td>
                <% if(selectedCourseIds.contains(c.getId())) { %>
                    <span class="badge bg-success">已选</span>
                <% } else { %>
                    <form action="<%= cp %>/studentEnroll" method="post" class="d-inline">
                        <input type="hidden" name="courseId" value="<%= c.getId() %>">
                        <button class="btn btn-sm btn-primary">选课</button>
                    </form>
                <% } %>
            </td>
        </tr>
        <% } %>
    </table>
    <% } %>
</div>
</body>
</html>
