<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String cp = request.getContextPath();
%>
<html>
<head>
    <title>学生注册</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-5">
            <div class="card shadow">
                <div class="card-header bg-success text-white text-center"><h4>学生账号注册</h4></div>
                <div class="card-body">
                    <% if(request.getAttribute("regMsg")!=null) { %>
                        <div class="alert alert-info"><%= request.getAttribute("regMsg") %></div>
                    <% } %>
                    <form action="<%= cp %>/studentRegister" method="post">
                        <div class="mb-3"><label>学号 / 登录账号</label><input type="text" name="username" class="form-control" required></div>
                        <div class="mb-3"><label>真实姓名</label><input type="text" name="realName" class="form-control" required></div>
                        <div class="mb-3"><label>登录密码</label><input type="password" name="password" class="form-control" required></div>
                        <button class="btn btn-success w-100">注册</button>
                        <a href="<%= cp %>/login.jsp" class="btn btn-secondary w-100 mt-2">返回登录</a>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
