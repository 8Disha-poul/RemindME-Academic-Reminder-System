<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="model.ClassModel1, model.Student, java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Student</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/updateform.css">
</head>
<body>
<%
Student s = (Student) request.getAttribute("student");
List<ClassModel1> classList =
    (List<ClassModel1>) request.getAttribute("classList");
%>

<div class="form-container">
<div class="form-box">

<h2>Edit Student</h2>

<form action="<%= request.getContextPath() %>/UpdateStudentServlet" method="post">

<input type="hidden" name="id" value="<%= s.getStudId() %>">

<input type="text" name="name" value="<%= s.getStudName() %>" required>

<input type="email" name="email" value="<%= s.getStudEmail() %>" required>

<input type="text" name="phone" value="<%= s.getPhone() %>" required>

<select name="classId">

<% for(ClassModel1 c : classList){ %>

<option value="<%= c.getClassId() %>"
<%= (c.getClassId() == s.getClassId()) ? "selected" : "" %>>

<%= c.getClassName() %>

</option>

<% } %>

</select>

<button type="submit">Update</button>

</form>

</div>
</div>
</body>
</html>