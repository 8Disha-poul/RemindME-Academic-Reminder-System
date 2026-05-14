<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="model.ClassModel1, java.util.*, model.Department" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Class</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/updateform.css">

</head>
<body>

<div class="form-container">

    <div class="form-box">

        <h2>Edit Class</h2>

        <%
            ClassModel1 c = (ClassModel1) request.getAttribute("class");
            List<Department> deptList = (List<Department>) request.getAttribute("deptList");
        %>

        <form action="<%= request.getContextPath() %>/UpdateClassServlet" method="post">

            <input type="hidden" name="id" value="<%= c.getClassId() %>">

            <input type="text" name="name" value="<%= c.getClassName() %>" placeholder="Enter Name" required>

            

            <select name="deptId" required>
                <option value="">Select Department</option>

                <% for(Department d : deptList) { %>
                    <option value="<%= d.getDeptId() %>"
                        <%= (d.getDeptId() == c.getDeptId()) ? "selected" : "" %>>
                        <%= d.getName() %>
                    </option>
                <% } %>
            </select>

            <button type="submit">Update</button>

        </form>

        <!-- Back Link -->
        <a class="back-link" href="<%= request.getContextPath() %>/ViewClassServlet">
            ← Back to Manage Class
        </a>

    </div>

</div>


</body>
</html>