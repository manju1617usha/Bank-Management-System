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
<h2>BankUserRegistartionPage</h2>
<form action="regdetails">
<input placeholder=" Enter the User name" name="name"><br>
<input placeholder="Enter the emailid" name="emailid"><br>
<input placeholder="Enter the  aadharnumber" name="aadharnumber"><br>
<input placeholder="Enter the mobileNumber" name="mobilenumber"><br>
<input placeholder="Enter the gender " name="gender"><br>
<input placeholder="Enter the address" name="address"><br>
<input placeholder="Enter thr amount" name="amount"><br>
<input type="Submit">
</form>
<% String msg=(String)request.getAttribute("exceptionmsg");%>
<%if(msg!=null) {%>
<%} %>ss
<%=msg %>
</center>
</body>
</html>