<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.Subject, model.ClassModel1" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Subjects</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/manage.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">

    <h2>Manage Subject</h2>

    <!-- ✅ SUCCESS / ERROR MESSAGE -->
    <%
String success = (String) request.getAttribute("success");
String error = (String) request.getAttribute("error");
%>

<% if("added".equals(success)) { %>
    <p class="success">Subject added successfully</p>
<% } %>

<% if("updated".equals(success)) { %>
    <p class="success">Subject updated successfully</p>
<% } %>

<% if("deleted".equals(success)) { %>
    <p class="success">Subject deleted successfully</p>
<% } %>

<% if(error != null) { %>
    <p class="error">Something went wrong</p>
<% } %>

     
    <!-- ✅ ADD FORM -->
    <div class="form-card">
        <form action="<%= request.getContextPath() %>/AddSubjectServlet" method="post">

            <input type="text" name="name" placeholder="Enter Subject Name" required>

            
            <!-- 🔥 Department Dropdown -->
            <select name="classId" required>
                <option value="">Select Class</option>

                <%
                    List<ClassModel1> classList =
                        (List<ClassModel1>) request.getAttribute("classList");

                    if(classList != null) {
                        for(ClassModel1 d : classList) {
                %>
                    <option value="<%= d.getClassId() %>">
                        <%= d.getClassName() %>
                    </option>
                <%
                        }
                    }
                %>
            </select>

            <button type="submit">Add Subject</button>

        </form>
    </div>


    <!-- ✅ PROFESSOR TABLE -->
    <h3>Subject List</h3>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            
            <th>Class</th>
            <th>Action</th>
        </tr>

        <%
            List<Subject> slist =
                (List<Subject>) request.getAttribute("subjectList");

            if(slist != null) {
                for(Subject s : slist) {
        %>
        <tr>
            <td><%= s.getSubId() %></td>
            <td><%= s.getSubName() %></td>
            
            <td><%= s.getClassName() %></td>
        <td>
         <a class="btn btn-delete" href="<%= request.getContextPath()%>/DeleteSubjectServlet?id=<%= s.getSubId() %>" onclick="return confirm('Are you sure?')">
                Delete
        </a>
       
         <a class="btn btn-edit" href="<%= request.getContextPath() %>/EditSubjectServlet?id=<%= s.getSubId() %>">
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