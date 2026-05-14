<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="model.ClassModel1, java.util.*, model.Subject" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Subject</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/updateform.css">

</head>
<body>

<div class="form-container">

    <div class="form-box">

        <h2>Edit Subject</h2>

        <%
            Subject s = (Subject) request.getAttribute("subject");
            List<ClassModel1> cList = (List<ClassModel1>) request.getAttribute("classList");
        %>

        <form action="<%= request.getContextPath() %>/UpdateSubjectServlet" method="post">

            <input type="hidden" name="id" value="<%= s.getSubId() %>">

            <input type="text" name="name" value="<%= s.getSubName() %>" placeholder="Enter Name" required>

            

            <select name="classId" required>
                <option value="">Select Class</option>

                <% for(ClassModel1 cl : cList) { %>
                    <option value="<%= cl.getClassId() %>"
                        <%= (s.getClassId() == cl.getClassId()) ? "selected" : "" %>>
                        <%= cl.getClassName() %>
                    </option>
                <% } %>
            </select>

            <button type="submit">Update</button>

        </form>

        <!-- Back Link -->
        <a class="back-link" href="<%= request.getContextPath() %>/ViewSubjectServlet">
            ← Back to Manage Class
        </a>

    </div>

</div>


</body>
</html>