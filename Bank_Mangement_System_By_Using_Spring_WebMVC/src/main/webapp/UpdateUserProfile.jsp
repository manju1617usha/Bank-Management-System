z<%@page import="com.bank.entity.BankUserDetails"%>
<%@page import="java.util.List"%>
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
<% BankUserDetails  bankUserDetails=(BankUserDetails)request.getAttribute("bankUserDetails");%>
<div class="container">
<h3>UpdateProfile</h3>
<form action="updatuser" >
<input value=<%=bankUserDetails.getId()%> hidden="true" name="id"><br>
<input value=<%=bankUserDetails.getName()%> name="name"><br>
<input value=<%=bankUserDetails.getEmailid()%> name="emailid"><br>
<input value=<%=bankUserDetails.getAadharnumber()%> name="aadharnumber"><br>
<input value=<%=bankUserDetails.getAddress() %> name="address"><br>
<input type="submit">
</div>
</form>
</center>
</body>
</html>