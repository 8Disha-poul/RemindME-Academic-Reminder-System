<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.Department, model.ClassModel1" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Classes</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/manage.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">

    <h2>Manage Class</h2>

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
        <form action="<%= request.getContextPath() %>/AddClassServlet" method="post">

            <input type="text" name="name" placeholder="Enter class Name" required>

            
            <!-- 🔥 Department Dropdown -->
            <select name="deptId" required>
                <option value="">Select Department</option>

                <%
                    List<Department> deptList =
                        (List<Department>) request.getAttribute("deptList");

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

            <button type="submit">Add Class</button>

        </form>
    </div>


    <!-- ✅ PROFESSOR TABLE -->
    <h3>Class List</h3>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            
            <th>Department</th>
            <th>Action</th>
        </tr>

        <%
            List<ClassModel1> clist =
                (List<ClassModel1>) request.getAttribute("classList");

            if(clist != null) {
                for(ClassModel1 c : clist) {
        %>
        <tr>
            <td><%= c.getClassId() %></td>
            <td><%= c.getClassName() %></td>
            
            <td><%= c.getDeptName() %></td>
        <td>
         <a class="btn btn-delete" href="<%= request.getContextPath()%>/DeleteClassServlet?id=<%= c.getClassId() %>" onclick="return confirm('Are you sure?')">
                Delete
        </a>
       
         <a class="btn btn-edit" href="<%= request.getContextPath() %>/EditClassServlet?id=<%= c.getClassId() %>">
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