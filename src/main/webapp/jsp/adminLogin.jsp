<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/Login.css">

    <script>
    function validateForm() {

        let email = document.getElementById("email").value.trim();
        let password = document.getElementById("password").value.trim();

        let emailError = document.getElementById("emailError");
        let passwordError = document.getElementById("passwordError");

        // clear previous messages
        emailError.innerHTML = "";
        passwordError.innerHTML = "";

        let valid = true;

        // email regex
        let emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;

        // password regex
        let passwordPattern =
            /^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&]).{8,}$/;

        // email validation
        if (!emailPattern.test(email)) {

            emailError.innerHTML =
                "Please enter a valid email address";

            valid = false;
        }

        // password validation
        if (!passwordPattern.test(password)) {

            passwordError.innerHTML =
                "Password must contain 8 characters, one digit and one special character";

            valid = false;
        }

        return valid;
    }
    </script>
</head>

<body>


<jsp:include page="/jsp/components/navbar.jsp"></jsp:include>


<div class="login-container">

    <h2>Admin Login</h2>
    <p class="subtitle">Manage your system securely</p>

   <form name="loginForm"
      action="<%= request.getContextPath() %>/AdminLoginServlet"
      method="post"
      onsubmit="return validateForm()">

    <input type="text" name="email" id="email" placeholder="Enter Email" required>

    <div id="emailError" class="validation-error"></div>

    <input type="password" name="password" id="password" placeholder="Enter Password" required>

    <div id="passwordError" class="validation-error"></div>

    <div class="forgot">
       <a href="<%=request.getContextPath()%>/jsp/forgotPassword.jsp">
           Forgot Password?
       </a>
   </div>

    <button type="submit">Login</button>

</form>
     
   
    <% if(request.getParameter("error") != null) { %>
        <p class="error">Invalid email or password</p>
    <% } %>

</div>

</body>
</html>