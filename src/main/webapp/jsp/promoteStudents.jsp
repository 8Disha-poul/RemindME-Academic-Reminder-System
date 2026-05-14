<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*,model.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Promote Students</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/promoteStudentscss.css">

<jsp:include page="components/navbar.jsp" />

<div class="promote-container">

    <h2>Promote Students</h2>

    <p class="warning">
        ⚠ Final year students will be removed
    </p>

    <form action="<%=request.getContextPath()%>/PromoteStudentsServlet" method="post">

        <select name="classId" required>

        <%
        List<model.ClassModel1> classList =
        (List<model.ClassModel1>) request.getAttribute("classList");

        for(model.ClassModel1 c : classList){
        %>

        <option value="<%=c.getClassId()%>">
        <%=c.getClassName()%>
        </option>

        <% } %>

        </select>

        <button type="submit" onclick="return confirm('Are you sure?')">
            Promote Students
        </button>

    </form>

    <%
    if(request.getParameter("msg") != null){
    %>
        <p class="success-msg">Students promoted successfully!</p>
    <% } %>

</div>
</body>
</html>