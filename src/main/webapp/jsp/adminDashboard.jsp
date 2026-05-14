<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/adminDashboard.css">

    <!-- Chart.js -->
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>

<body>

<!-- NAVBAR -->
<jsp:include page="components/navbar.jsp"></jsp:include>

<div class="container">

    <!-- MANAGE SECTION -->
    <h2>Manage</h2>

    <div class="card-container">
        <div class="card" onclick="location.href='<%= request.getContextPath() %>/ViewDepartmentServlet'">
            <h3>Department</h3>
        </div>

        <div class="card" onclick="location.href='<%= request.getContextPath() %>/ViewProfessorServlet'">
            <h3>Professor</h3>
        </div>

        <div class="card" onclick="location.href='<%= request.getContextPath() %>/ViewClassServlet'">
            <h3>Classes</h3>
        </div>
    </div>

    <!-- STATS -->
    <h2>Overview</h2>

    <div class="card-container">
        <div class="small-card">
            <h3>Students</h3>
            <p><%= request.getAttribute("studentCount") %></p>
        </div>

        <div class="small-card">
            <h3>Professors</h3>
            <p><%= request.getAttribute("professorCount") %></p>
        </div>

        <div class="small-card">
            <h3>Departments</h3>
            <p><%= request.getAttribute("departmentCount") %></p>
        </div>
    </div>

    <!-- CHART -->
    <h2>Activity</h2>

    <div class="chart-box">
        <canvas id="myChart"></canvas>
    </div>

</div>

<%
Map<String, int[]> stats = (Map<String, int[]>) request.getAttribute("stats");

String labels = "";
String assignments = "";
String quizzes = "";

if(stats != null){
    for(Map.Entry<String, int[]> e : stats.entrySet()){

        labels += "'" + e.getKey() + "',";
        assignments += e.getValue()[0] + ",";
        quizzes += e.getValue()[1] + ",";
    }
}
%>

<script>
    const ctx = document.getElementById('myChart');

    new Chart(ctx, {
        type: 'bar',
        data: {
            labels: [<%= labels %>],
            datasets: [
                {
                    label: 'Assignments',
                    data: [<%= assignments %>],
                    backgroundColor: '#C47BE4'
                },
                {
                    label: 'Quizzes',
                    data:  [<%= quizzes %>],
                    backgroundColor: '#7132CA'
                }
            ]
        }
    });
</script>

</body>
</html>