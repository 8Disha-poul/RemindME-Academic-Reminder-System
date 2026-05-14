<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/manage.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />


<div class="container">

    <h2>Manage Departments</h2>

    <!-- ADD CARD -->
    <div class="form-card">
        <form action="<%= request.getContextPath() %>/AddDepartmentServlet" method="post">
            <input type="text" name="deptName" placeholder="Enter Department Name" required>
            <button type="submit">Add Department</button>
        </form>
    </div>

    <!-- SUCCESS -->
    <%
String success = request.getParameter("success");
%>

<% if("updated".equals(success)) { %>
    <p class="success">Professor details updated successfully</p>
<% } %>

<% if("deleted".equals(success)) { %>
    <p class="success">Professor details deleted successfully</p>
<% } %>

<% if("added".equals(success)) { %>
    <p class="success">Professor added successfully</p>
<% } %>

<% if(request.getParameter("error") != null) { %>
    <p class="error">Something went wrong</p>
<% } %>

    <!-- TABLE CARD -->
    <div class="table-card">
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Actions</th>
            </tr>

            <%
                java.util.List<model.Department> list =
                    (java.util.List<model.Department>) request.getAttribute("deptlist");

                if(list != null) {
                    for(model.Department d : list) {
            %>
            <tr>
                <td><%= d.getDeptId() %></td>
                <td><%= d.getName() %></td>
                
                <td>
            <a class="btn btn-edit"
               href="jsp/updateDepartment.jsp?id=<%= d.getDeptId() %>&name=<%= d.getName() %>">
               Edit
            </a>

            <a class="btn btn-delete"
               href="<%= request.getContextPath() %>/DeleteDepartmentServlet?id=<%= d.getDeptId() %>"
               onclick="return confirm('Are you sure?')">
               Delete
            </a>
        </td>
        
            </tr>
            <%
                    }
                }
            %>
            
        </table>
    </div>

</div>

</body>
</html>