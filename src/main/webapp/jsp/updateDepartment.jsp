<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Department</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/updateform.css">
</head>

<body>

<div class="form-container">

    <div class="form-box">

        <h2>Edit Department</h2>

        <%
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
        %>

        <form action="<%= request.getContextPath() %>/UpdateDepartmentServlet" method="post">

            <input type="hidden" name="id" value="<%= id %>">

            <input type="text" name="deptName" value="<%= name %>" required>

            <button type="submit">Update</button>

        </form>

        <a class="back-link" href="<%= request.getContextPath() %>/ViewDepartmentServlet">
            ← Back
        </a>

    </div>

</div>

</body>
</html>