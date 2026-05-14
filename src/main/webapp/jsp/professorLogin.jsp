<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Professor Login</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/Login.css">

    <script>
    
    function validateForm() {

        let email = document.getElementById("email").value.trim();
        let password = document.getElementById("password").value.trim();

        let emailError = document.getElementById("emailError");
        let passwordError = document.getElementById("passwordError");

        // clear old messages
        emailError.innerHTML = "";
        passwordError.innerHTML = "";

        let valid = true;

        // Better email regex
        let emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        // Password regex
        let passwordPattern =
            /^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&]).{8,}$/;

        // Email validation
        if (!emailPattern.test(email)) {

            emailError.innerHTML =
                "Please enter a valid email address";

            valid = false;
        }

        // Password validation
        if (!passwordPattern.test(password)) {

            passwordError.innerHTML =
                "Password must contain at least 8 characters, one digit and one special character";

            valid = false;
        }

        return valid;
    }
    
    </script>
</head>

<body>

<!-- NAVBAR -->
<jsp:include page="/jsp/components/navbar.jsp"></jsp:include>

<!-- LOGIN CARD -->
<div class="login-container">

    <h2>Professor Login</h2>
    <p class="subtitle">Manage your Activities Securely</p>

    <form name="loginForm" action="<%= request.getContextPath() %>/ProfessorLoginServlet" method="post" onsubmit="return validateForm()">

        <input type="text"
       id="email"
       name="email"
       placeholder="Enter Email"
       required>

<div id="emailError" class="validation-error"></div>

<input type="password"
       id="password"
       name="password"
       placeholder="Enter Password"
       required>

<div id="passwordError" class="validation-error"></div>
        

        <button type="submit">Login</button>
        <div class="forgot">
<a href="<%=request.getContextPath()%>/jsp/forgotPassword.jsp">
Forgot Password?
</a>
</div>

    </form>
     
    <!-- Error from backend -->
    <% if(request.getParameter("error") != null) { %>
        <p class="error">Invalid email or password</p>
    <% } %>

</div>

</body>
</html>