<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>update Password </title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/changePassword.css">
</head>
<body>
<%



    if(session.getAttribute("profId") == null &&
       session.getAttribute("studentId") == null && session.getAttribute("admin")!=null)
        {
        response.sendRedirect("index.jsp");
    }

%>
<%
if(request.getAttribute("error")!=null){
	%>
	<div class="error">Password mismatch</div> <% 
}%>
<% if(request.getAttribute("err")!=null){
	%>
	<div class="error">Password mismatch</div> <% 
}%>
<div class="form-container">
    <div class="form-box">
    <% if(session.getAttribute("profId") != null) { %>
       <h2>Professor - Update Password</h2>
    <% } %>
    
    <% if(session.getAttribute("admin") == null && session.getAttribute("profId") == null && session.getAttribute("studentId") == null) { %>
       <h2>Admin - Update Password</h2>
    <% } %>
    
    <% if(session.getAttribute("studentId") != null) { %>
       <h2>Student - Update Password</h2>
    <% } %>
    
    <%
String role = request.getParameter("role");
%>
    <form action="<%=request.getContextPath() %>/ChangePasswordServlet" method="post">
    <% if("admin".equals(role)) { %>
    <input type="email" name="email" placeholder="Enter Admin Email" required>
     <%}%>

    <input type="password" name="newPassword" placeholder="Enter New Password" required>

    <input type="password" name="confirmPassword" placeholder="Confirm Password" required>

    <button type="submit">Update Password</button>

</form>

    </div>
</div>
</body>
</html>