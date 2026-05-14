<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Verify OTP</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/forgotPassword.css">

</head>
<body>

<div class="container">

    <div class="card otp-card">

        <h2>Verify OTP</h2>

        <p class="subtitle">
            Enter the 6-digit OTP sent to your email
        </p>

        <% if(request.getParameter("error") != null) { %>
            <div class="error-box">
                Invalid OTP
            </div>
        <% } %>

        <form action="<%=request.getContextPath()%>/VerifyOtpServlet"
              method="post">

            <input type="text"
                   name="otp"
                   maxlength="6"
                   placeholder="Enter OTP"
                   required>

            <button type="submit">
                Verify OTP
            </button>

        </form>

    </div>

</div>

</body>
</html>