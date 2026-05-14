<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NavBar</title>
            <link rel="stylesheet" href="<%= request.getContextPath() %>/css/navbar.css">
</head>
<body>
<div class="navbar">
    <h1>RemindME</h1>

    <div class="nav-links">

        <% 
            String admin = (String) session.getAttribute("admin");
            String student = (String) session.getAttribute("student");
            String professor = (String) session.getAttribute("professor");
        %>

        <% if(admin != null) { %>
            <!-- ADMIN NAVBAR -->
            <a href="<%= request.getContextPath() %>/AdminDashboardServlet">Dashboard</a>

            <a href="<%= request.getContextPath() %>/ViewDepartmentServlet">Departments</a>

           <a href="<%= request.getContextPath() %>/ViewProfessorServlet">Professors</a>

           <a href="<%= request.getContextPath() %>/ViewClassServlet">Classes</a>
           
            <a href="<%= request.getContextPath() %>/LogoutServlet">Logout</a>

        <% } else { %>
            <!-- STUDENT / PROFESSOR NAVBAR -->
            <%if(student==null && professor==null && admin==null){ %>
            <a href="<%= request.getContextPath() %>/jsp/index.jsp#hero">Home</a>
            <a href="<%= request.getContextPath() %>/jsp/index.jsp#quicklinks">Quick Links</a>
            <a href="<%= request.getContextPath() %>/jsp/index.jsp#about">About Us</a>
            <%} %>

            <% if(student != null) { %>
            <a href="<%= request.getContextPath() %>/StudentDashboardServlet">Dashboard</a>
            <a href="<%= request.getContextPath() %>/jsp/index.jsp#hero">Home</a>
            <a href="<%= request.getContextPath() %>/LogoutServlet">Logout</a>
            <% }%>
            <% if(professor != null) { %>
            <a href="<%= request.getContextPath() %>/jsp/professorDashboard.jsp">Dashboard</a>
            <a href="<%= request.getContextPath() %>/jsp/index.jsp#hero">Home</a>
            <a href="<%= request.getContextPath() %>/LogoutServlet">Logout</a>
            <% }
            %>

        <% } %>

    </div>
</div>
</body>
</html>