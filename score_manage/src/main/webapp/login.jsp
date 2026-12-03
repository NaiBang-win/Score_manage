<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>成绩管理系统</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-5">
            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center"><h4>学生成绩管理系统</h4></div>
                <div class="card-body">
                    <% if(request.getAttribute("errorMsg")!=null) { %>
                        <div class="alert alert-danger"><%= request.getAttribute("errorMsg") %></div>
                    <% } %>
                    <form action="login" method="post">
                        <div class="mb-3"><label>账号</label><input type="text" name="username" class="form-control" required></div>
                        <div class="mb-3"><label>密码</label><input type="password" name="password" class="form-control" required></div>
                        <button class="btn btn-primary w-100">登录</button>
                    </form>
                    <div class="text-center mt-3">
                        <a href="student_register.jsp">学生注册</a>
                        <div class="text-muted small mt-2">教师账号由管理员创建</div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
