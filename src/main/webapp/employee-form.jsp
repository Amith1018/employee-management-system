<%@ page contentType="text/html;charset=UTF-8" %><%@ page import="com.amith.ems.model.Employee" %><% Employee employee=(Employee)request.getAttribute("employee"); %>
<!DOCTYPE html><html><head><title>Employee Form</title><link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"></head><body class="bg-light">
<main class="container py-5"><div class="card shadow-sm p-4 mx-auto" style="max-width:650px"><h2>Employee Details</h2><% if(request.getAttribute("error")!=null){ %><div class="alert alert-danger"><%=request.getAttribute("error")%></div><% } %>
<form method="post" action="employees"><input type="hidden" name="id" value="<%=employee==null?"":employee.getId()%>">
<label class="form-label">Full name</label><input class="form-control mb-3" name="name" value="<%=employee==null?"":employee.getName()%>" required>
<label class="form-label">Email</label><input class="form-control mb-3" type="email" name="email" value="<%=employee==null?"":employee.getEmail()%>" required>
<label class="form-label">Department</label><input class="form-control mb-3" name="department" value="<%=employee==null?"":employee.getDepartment()%>" required>
<label class="form-label">Salary</label><input class="form-control mb-3" type="number" min="0" step=".01" name="salary" value="<%=employee==null?"":employee.getSalary()%>" required>
<button class="btn btn-primary">Save</button> <a class="btn btn-secondary" href="employees">Cancel</a></form></div></main></body></html>
