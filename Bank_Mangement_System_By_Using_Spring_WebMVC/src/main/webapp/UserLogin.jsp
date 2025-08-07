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
<h4>UserLogin</h4>
<form action="userLoginRequest">
<input placeholder="Enter the User id" name="id"><br>
<button type="Submit">Login</button>
</form>
<% String msg=(String)request.getAttribute("exceptionmsg");%>
<%if(msg!=null) { %>
<%=msg %>
<%} %>
</center>
</body>
</html>