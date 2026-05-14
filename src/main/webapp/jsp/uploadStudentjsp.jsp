<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Upload Students</title>
</head>
<body>
<form action="<%= request.getContextPath() %>/UploadStudentServlet"
      method="post"
      enctype="multipart/form-data">

    <input type="file" name="file" accept=".csv" required>
    <button type="submit">Upload Students</button>

</form>
</body>
</html>