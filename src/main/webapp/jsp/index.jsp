<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/home.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>

<body>

<!-- NAVBAR -->
<jsp:include page="components/navbar.jsp"></jsp:include>
<% if(request.getParameter("reset") != null) { %>

    <div style="
    width:70%;
    margin:20px auto;
    padding:15px 20px;
    background:#f3edff;
    color:#4b2aad;
    border-left:6px solid #6a5acd;
    border-radius:12px;
    text-align:center;
    font-size:15px;
    font-weight:500;
    box-shadow:0 4px 12px rgba(106,90,205,0.15);
">
    Password updated successfully! Please login with your new password.
</div>

<% } %>
<!-- HERO SECTION -->
<section class="hero" id="hero">

    <h2>Welcome to RemindME</h2>
    <p>Your smart academic reminder system</p>

    <div class="login-cards">

        <div class="card">
        <i class="fas fa-user-graduate icon"></i>
            <h3>Student Login</h3>
            <a href="<%= request.getContextPath() %>/jsp/studentLogin.jsp">Login</a>
        </div>

        <div class="card">
        <i class="fas fa-chalkboard-teacher icon"></i>
            <h3>Professor Login</h3>
            <a href="<%= request.getContextPath() %>/jsp/professorLogin.jsp">Login</a>
        </div>

    </div>

</section>

<!-- QUICK LINKS -->
<section class="links" id="quicklinks">
    <h2>Quick Links</h2>

    <div class="link-box">
        <a href="https://www.jspmrscoe.edu.in/">College Website</a>
        <a href="https://learnerrscoe.edupluscampus.com/">ERP Portal</a>
        <a href="https://www.linkedin.com/school/jspm-s-rajarshi-shahu-college-of-engineering/posts/?feedView=all">LinkedIn</a>
    </div>
</section>

<!-- ABOUT US -->
<section class="about" id="about">
    <h2>About Us</h2>

    <p>
        RemindME is designed to simplify academic communication between students and professors.
        It helps in managing assignments, quizzes, and notifications efficiently,
        ensuring no important academic activity is missed.
    </p>

    <div class="dev">
         <br>
        <p> Developed by: <b>Disha Poul</b></p>
        <a href="https://www.linkedin.com/in/disha-poul8/">LinkedIn</a>
        <a href="mailto:dishapoul808@gmail.com">Email</a>
        <p>Developed by: <b>Pooja Yadav</b></p>
        <a href="https://www.linkedin.com/in/pooja-yadav/">LinkedIn</a>
        <a href="mailto:poojayadav7807@gmail.com">Email</a>
    </div>
</section>

<!-- FOOTER -->
<footer>
    <p>© 2026 RemindME | Smart Academic Reminder System</p>
     <a href="<%= request.getContextPath() %>/jsp/adminLogin.jsp" class="admin-link">
        <i class="fas fa-user-shield"></i> Admin Login
    </a>
</footer>

</body>
</html>
