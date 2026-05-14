<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Professor Dashboard</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/professorDashboard.css">

</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">

    <h2>Welcome Professor</h2>

    <h3 class="section-title">Manage</h3>

    <div class="card-container">

        <a href="<%= request.getContextPath() %>/ViewSubjectServlet" class="card">
            <h3>Subjects</h3>
            <p>Add / Update / Delete</p>
        </a>

        <a href="<%= request.getContextPath() %>/ViewStudentServlet" class="card">
            <h3>Students</h3>
            <p>Add / Delete</p>
        </a>

        <a href="<%= request.getContextPath() %>/LoadAssignTaskServlet" class="card">
            <h3>Assign Quiz / Assignment</h3>
            <p>Create tasks for class</p>
        </a>

        <a href="<%= request.getContextPath() %>/LoadViewTasksServlet" class="card">
            <h3>View Tasks</h3>
            <p>Select class & view</p>
        </a>

        <a href="<%= request.getContextPath() %>/LoadPromotePageServlet" class="card">
            <h3>Promote Students</h3>
            <p>Upgrade to next class</p>
        </a>

    </div>

</div>

</body>
</html>