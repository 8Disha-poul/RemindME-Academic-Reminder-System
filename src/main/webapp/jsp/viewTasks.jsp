<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*, model.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Tasks</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/viewTasks.css">
</head>
<body>
<jsp:include page="components/navbar.jsp" />

<form method="get" action="ViewTasksServlet">
<h2 style="
    text-align:center;
    margin-top:25px;
    margin-bottom:10px;
    color:#6a5acd;
    font-weight:600;
    border-bottom:2px solid #6a5acd;
    display:inline-block;
    padding-bottom:5px;
    position:relative;
    left:50%;
    transform:translateX(-50%);
">
    Select Class to View Assigned Tasks
</h2> 

<select name="classId" onchange="this.form.submit()">

<%
List<model.ClassModel1> classList =
(List<model.ClassModel1>) request.getAttribute("classList");

int selectedClassId =
(request.getAttribute("selectedClassId") != null)
? (int) request.getAttribute("selectedClassId") : 1;

for(model.ClassModel1 c : classList){
%>

<option value="<%=c.getClassId()%>"
<%= (c.getClassId()==selectedClassId)?"selected":"" %>>
<%=c.getClassName()%>
</option>

<% } %>
</select>

</form>


<table class="task-table">

<tr>
<th>Subject</th>
<th>Type</th>
<th>Start</th>
<th>Deadline</th>
</tr>

<%
List<model.Task> list =
(List<model.Task>) request.getAttribute("taskList");

if(list != null){
for(model.Task t : list){
%>

<tr>
<td><%=t.getSubname()%></td>
<td><%=t.getTaskType()%></td>
<td><%=t.getStartTime()%></td>
<td><%=t.getDeadline()%></td>
</tr>

<% } } %>

</table>
</body>
</html>