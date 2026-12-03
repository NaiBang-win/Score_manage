<%@ page import="com.score.model.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser==null || !"admin".equals(loginUser.getUserType())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String cp = request.getContextPath();
%>
<html>
<head>
    <title>添加教师</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">添加教师账号</span>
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
                    <form action="<%= cp %>/adminAddTeacher" method="post">
                        <div class="mb-3"><label>登录账号</label><input type="text" name="username" class="form-control" required></div>
                        <div class="mb-3"><label>真实姓名</label><input type="text" name="realName" class="form-control" required></div>
                        <div class="mb-3"><label>初始密码</label><input type="text" name="password" class="form-control" value="123456" required></div>
                        <button class="btn btn-primary w-100">创建教师账号</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
