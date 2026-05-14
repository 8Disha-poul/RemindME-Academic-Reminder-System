<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Forgot Password</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/forgotPassword.css">

</head>
<body>

<div class="container">

    <div class="card">
    <a href="<%=request.getContextPath()%>/jsp/index.jsp"
   class="back-link">

   &#8592; Back to Home

</a>

        <h2>Forgot Password</h2>

        <p class="subtitle">
            Enter your registered email to receive OTP
        </p>

        <% if(request.getParameter("error") != null) { %>
            <div class="error-box">
                Invalid Email
            </div>
        <% } %>

        <form action="<%=request.getContextPath()%>/SendOtpServlet"
              method="post">

            <input type="email"
                   name="email"
                   placeholder="Enter Registered Email"
                   required>

            <select name="role" required>
                <option value="">Select Role</option>
                <option value="admin">Admin</option>
                <option value="professor">Professor</option>
                <option value="student">Student</option>
            </select>

            <button type="submit">
                Send OTP
            </button>

        </form>

    </div>

</div>

</body>
</html>