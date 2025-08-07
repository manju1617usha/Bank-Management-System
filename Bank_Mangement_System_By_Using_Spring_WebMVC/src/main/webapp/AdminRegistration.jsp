<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
<h4>Admin Registration</h4>
<form action="adminregistration">
<input  placeholder="Enter Admin Emaild" name="emailid" ><br>
<input  placeholder="Enter Admin password"  name="password"><br>
<input  placeholder="Enter Role"  name="role"><br>
<input type ="submit">
</form>
<% String msg=(String)request.getAttribute("adminexceptionmsg");%>
<%if(msg!=null){ %>
<%=msg %>
<%} %>
</center>
</body>
</html>