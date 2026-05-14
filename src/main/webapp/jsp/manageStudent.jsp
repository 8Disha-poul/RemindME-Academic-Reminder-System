<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Student</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/manageStudent.css">
</head>
<body>
<jsp:include page="components/navbar.jsp"></jsp:include>
<form action="<%= request.getContextPath() %>/UploadStudentServlet"
      method="post"
      enctype="multipart/form-data"
      class="upload-form">

    <input type="file" name="file" accept=".csv" required>
    <button type="submit">Upload Students</button>

</form><% 
String success = (String) request.getAttribute("success");
String error = (String) request.getAttribute("error");
%>

<% if("uploaded".equals(success)) { %>
    <p class="success">Students added successfully</p>
<% } %>

<% if("updated".equals(success)) { %>
    <p class="success">Student updated successfully</p>
<% } %>

<% if("deleted".equals(success)) { %>
    <p class="success">Student deleted successfully</p>
<% } %>

<% if(error != null) { %>
    <p class="error">Something went wrong </p><%} %>
<form method="get" action="<%= request.getContextPath() %>/ViewStudentServlet">

<select name="classId" onchange="this.form.submit()">

<%
List<model.ClassModel1> classList =(List<model.ClassModel1>) request.getAttribute("classList");

int selectedClassId =(request.getAttribute("selectedClassId") != null)? (int) request.getAttribute("selectedClassId") : 1;

if(classList != null){
for(model.ClassModel1 c : classList){
%>

<option value="<%= c.getClassId() %>"
<%= (c.getClassId() == selectedClassId) ? "selected" : "" %>>
<%= c.getClassName() %>
</option>

<% } } %>

</select>

</form>

<table class="student-table">

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Class</th>
<th>Phone</th>
<th>Actions</th>
</tr>

<%
List<model.Student> list =(List<model.Student>) request.getAttribute("studentList");

if(list != null){
for(model.Student s : list){
%>

<tr>
<td><%= s.getStudId() %></td>
<td><%= s.getStudName() %></td>
<td><%= s.getStudEmail() %></td>
<td><%=s.getClassName() %></td>
<td><%= s.getPhone() %></td>
<td>
<a href="<%= request.getContextPath() %>/EditStudentServlet?id=<%= s.getStudId() %>" class="edit-btn">Edit</a>
<a href="<%= request.getContextPath() %>/DeleteStudentServlet?id=<%= s.getStudId() %>" onclick="return confirm('Are you sure ?')" class="delete-btn">Delete</a>
</td>
</tr>

<%}  }%>

</table>
</body>
</html>