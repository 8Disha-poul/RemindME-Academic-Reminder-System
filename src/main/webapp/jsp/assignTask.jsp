<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*, model.TaskCategory"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Assign Task</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/assignTask.css">
</head>
<body>
<jsp:include page="components/navbar.jsp" />
<%
String error = request.getParameter("error");
String success=request.getParameter("success");
%>
<%if(success.equals("assigned")){ %>
<div class="success-msg">
    Task Assigned successfully
</div>
<%} %>
<% 
if(error.equals("yes")){
%>
    <div class="error-msg">
    Failed to assign task. Please try again.
</div>
<%
}
%>

<h2 style="text-align:center; margin-top:30px;">Assign Task</h2>
<form action="<%=request.getContextPath()%>/AssignTaskServlet" method="post">

    <!-- CLASS -->
    <select name="classId" id="classId" required>
        <option value="">Select Class</option>

        <%
        List<model.ClassModel1> classList =
            (List<model.ClassModel1>) request.getAttribute("classList");

        if(classList != null){
            for(model.ClassModel1 c : classList){
        %>
            <option value="<%=c.getClassId()%>"><%=c.getClassName()%></option>
        <%
            }
        }
        %>
    </select>

    <!-- SUBJECT (dynamic) -->
    <select name="subId" id="subjectId" required>
        <option value="">Select Subject</option>
    </select>
    <script>
console.log("Subject dropdown exists?", document.getElementById("subjectId"));
</script>

    <!-- TASK TYPE -->
    <select name="tcatId" required>
        <option value="">Select Task Type</option>

        <%
        List<model.TaskCategory> tlist = (List<model.TaskCategory>) request.getAttribute("tcatList");

        if(tlist != null){
            for(model.TaskCategory t : tlist){
        %>
             <option value="<%=t.getTcatId()%>"><%=t.getTcatName()%></option>
        <% } }%>
    </select>

    <!-- starttime  and DEADLINE -->
    <label>Start Time</label>
    
    <input type="datetime-local" name="starttime" required>
    
    <label>End Time</label>
    
    <input type="datetime-local" name="deadline" required>
    
    <button type="submit">Assign Task</button>

</form>

<script>
document.getElementById("classId").addEventListener("change", function() {

    let classId = this.value;

    fetch("<%=request.getContextPath()%>/GetSubjectsServlet?classId=" + classId)
    .then(res => res.json())
    .then(data => {

        console.log("Parsed JSON:", data);

        let subjectDropdown = document.getElementById("subjectId");
        subjectDropdown.innerHTML = "<option value=''>Select Subject</option>";

        data.forEach(sub => {

            console.log("Sub:", sub);

            let option = document.createElement("option");
            option.value = sub.subId;
            option.textContent = sub.subName;

            subjectDropdown.appendChild(option);
        });

    })
    .catch(err => console.error(err));
});
</script>

</body>
</html>