<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Admin Login</title><link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"></head>
<body class="bg-light"><main class="container"><div class="card shadow-sm p-4 mx-auto mt-5" style="max-width:430px"><h2>Employee Portal</h2><p class="text-muted">Administrator sign in</p>
<% if(request.getAttribute("error")!=null){ %><div class="alert alert-danger"><%=request.getAttribute("error")%></div><% } %>
<form method="post" action="login"><label class="form-label">Username</label><input class="form-control mb-3" name="username" required><label class="form-label">Password</label><input class="form-control mb-3" type="password" name="password" required><button class="btn btn-primary w-100">Sign in</button></form></div></main></body></html>
