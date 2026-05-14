<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.Department, model.Professor" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Professor</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/manage.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">

    <h2>Manage Professors</h2>

    <!-- ✅ SUCCESS / ERROR MESSAGE -->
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

     
    <!-- ✅ ADD FORM -->
    <div class="form-card">
        <form action="<%= request.getContextPath() %>/AddProfessorServlet" method="post">

            <input type="text" name="name" placeholder="Enter Name" required>

            <input type="email" name="email" placeholder="Enter Email" required>

            <!-- 🔥 Department Dropdown -->
            <select name="deptId" required>
                <option value="">Select Department</option>

                <%
                    List<Department> deptList =
                        (List<Department>) request.getAttribute("deptlist");

                    if(deptList != null) {
                        for(Department d : deptList) {
                %>
                    <option value="<%= d.getDeptId() %>">
                        <%= d.getName() %>
                    </option>
                <%
                        }
                    }
                %>
            </select>

            <button type="submit">Add Professor</button>

        </form>
    </div>


    <!-- ✅ PROFESSOR TABLE -->
    <h3>Professor List</h3>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Department</th>
            <th>Action</th>
        </tr>

        <%
            List<Professor> profList =
                (List<Professor>) request.getAttribute("proflist");

            if(profList != null) {
                for(Professor p : profList) {
        %>
        <tr>
            <td><%= p.getProfId() %></td>
            <td><%= p.getProfName() %></td>
            <td><%= p.getProfEmail() %></td>
            <td><%= p.getDeptName() %></td>
        <td>
         <a class="btn btn-delete" href="<%= request.getContextPath()%>/DeleteProfessorServlet?id=<%= p.getProfId() %>" onclick="return confirm('Are you sure?')">
                Delete
        </a>
       
         <a class="btn btn-edit" href="<%= request.getContextPath() %>/UpdateProfessorServlet?id=<%= p.getProfId() %>">
                Edit
        </a>
       </td>
</tr>
    <%
                }
            }
        %>
        
    </table>

</div>

</body>
</html>