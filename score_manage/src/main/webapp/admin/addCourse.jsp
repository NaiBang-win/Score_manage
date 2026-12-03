<%@ page import="com.score.model.User" %>
<%@ page import="com.score.dao.UserDAO" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"admin".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
    List<User> teacherList = new UserDAO().getTeachers();
%>
<html>
<head>
    <title>添加课程</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">添加课程</span>
        <a href="<%= cp %>/admin/index.jsp" class="btn btn-outline-light btn-sm">返回后台</a>
    </div>
</nav>
<div class="container mt-4">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow">
                <div class="card-body">
                    <% if(request.getAttribute("msg")!=null) { %>
                        <div class="alert alert-info"><%= request.getAttribute("msg") %></div>
                    <% } %>
                    <% if(teacherList.isEmpty()) { %>
                        <div class="alert alert-warning">还没有教师账号，请先添加教师。</div>
                    <% } else { %>
                    <form action="<%= cp %>/adminAddCourse" method="post">
                        <div class="mb-3"><label>课程名</label><input type="text" name="courseName" class="form-control" required></div>
                        <div class="mb-3"><label>学期</label><input type="text" name="term" class="form-control" placeholder="例如 2026-2027-1" required></div>
                        <div class="mb-3">
                            <label>授课老师</label>
                            <select name="teacherId" class="form-select" required>
                                <% for(User teacher : teacherList) { %>
                                <option value="<%= teacher.getId() %>"><%= teacher.getRealName() %>（<%= teacher.getUsername() %>）</option>
                                <% } %>
                            </select>
                        </div>
                        <button class="btn btn-success w-100">添加课程</button>
                    </form>
                    <% } %>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
