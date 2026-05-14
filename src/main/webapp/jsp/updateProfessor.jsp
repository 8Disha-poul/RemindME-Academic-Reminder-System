<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Professor, java.util.*, model.Department" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Professor</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/updateform.css">
</head>

<body>

<div class="form-container">

    <div class="form-box">

        <h2>Edit Professor</h2>

        <%
            Professor p = (Professor) request.getAttribute("prof");
            List<Department> deptList = (List<Department>) request.getAttribute("deptList");
        %>

        <form action="<%= request.getContextPath() %>/EditProfessorServlet" method="post">

            <input type="hidden" name="id" value="<%= p.getProfId() %>">

            <input type="text" name="name" value="<%= p.getProfName() %>" placeholder="Enter Name" required>

            <input type="email" name="email" value="<%= p.getProfEmail() %>" placeholder="Enter Email" required>

            <select name="deptId" required>
                <option value="">Select Department</option>

                <% for(Department d : deptList) { %>
                    <option value="<%= d.getDeptId() %>"
                        <%= (d.getDeptId() == p.getDeptId()) ? "selected" : "" %>>
                        <%= d.getName() %>
                    </option>
                <% } %>
            </select>

            <button type="submit">Update</button>

        </form>

        <!-- Back Link -->
        <a class="back-link" href="<%= request.getContextPath() %>/ViewProfessorServlet">
            ← Back to Manage Professors
        </a>

    </div>

</div>

</body>
</html>