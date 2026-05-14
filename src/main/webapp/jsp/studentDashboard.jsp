<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*,model.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>
</head>
<body>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/studentDashboard.css">

<jsp:include page="components/navbar.jsp" />

<h2 class="heading">My Tasks</h2>

<div class="task-container">

<%
List<model.StudentTask> list =
(List<model.StudentTask>) request.getAttribute("taskList");

if(list != null){
for(model.StudentTask t : list){

String status = t.getStatus();
String cssClass = "";

if(status.equals("pending")) cssClass = "pending";
else if(status.equals("completed")) cssClass = "completed";
else cssClass = "missed";
%>

<div class="task-card <%=cssClass%>">

    <h3><%=t.getSubName()%></h3>
    <p><b>Type:</b> <%=t.getTaskType()%></p>
    <p><b>Start:</b> <%=t.getStartTime()%></p>
    <p><b>Deadline:</b> <%=t.getDeadline()%></p>

    <p class="status"><%=status.toUpperCase()%></p>

</div>

<% } } %>

</div>
</body>
</html>