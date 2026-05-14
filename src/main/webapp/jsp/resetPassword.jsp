<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reset Password</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/forgotPassword.css">

<script>

function validateForm() {

    let pass =
        document.getElementById("newPassword").value;

    let confirm =
        document.getElementById("confirmPassword").value;

    let error =
        document.getElementById("passwordError");

    error.innerHTML = "";

    let pattern =
        /^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&]).{8,}$/;

    if(!pattern.test(pass)) {

        error.innerHTML =
            "Password must contain 8 characters, one digit and one special character";

        return false;
    }

    if(pass !== confirm) {

        error.innerHTML =
            "Passwords do not match";

        return false;
    }

    return true;
}

</script>

</head>
<body>

<div class="container">

    <div class="card">

        <h2>Reset Password</h2>

        <p class="subtitle">
            Create a secure new password
        </p>

        <form action="<%=request.getContextPath()%>/ResetPasswordServlet"
              method="post"
              onsubmit="return validateForm()">

            <input type="password"
                   id="newPassword"
                   name="newPassword"
                   placeholder="New Password"
                   required>

            <input type="password"
                   id="confirmPassword"
                   name="confirmPassword"
                   placeholder="Confirm Password"
                   required>

            <div id="passwordError"
                 class="validation-error"></div>

            <button type="submit">
                Reset Password
            </button>

        </form>

    </div>

</div>

</body>
</html>