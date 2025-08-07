<%@page import="com.bank.entity.BankUserDetails"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>

</style>
<body>
<center>
<h1>All Bank User Details</h1>
<% List <BankUserDetails> list=(List<BankUserDetails>)request.getAttribute("allBankUserDetails"); %>
<form action="filteruserbyusingname">
<input placeholder="Enter the User Name Or Gender" name="username" >
<input type="submit"></form>
<table border="1">
<tr>
<th>User Name</th>
<th>User emaildid</th>
<th>User mobileNumber</th>
<th>User aadharNumber</th>
<th>Gender</th>
<th>Address</th>
<th>Updation</th>
<th>Deletion</th>
</tr>
<% for(BankUserDetails bankUserDetails:list) { %>
<tr>
<td><%=bankUserDetails.getName() %></td>

 <% String mobileno=bankUserDetails.getMobilenumber()+"";%>
<td><%=mobileno.substring(0,3)+"****"+mobileno.substring(6,10)%></td>

<td><%=bankUserDetails.getEmailid() %></td>

 <%String aadharno=bankUserDetails.getAadharnumber()+"";%>
<td><%= aadharno.substring(0,3)+"******"+aadharno.substring(8,12)%></td>

<td><%=bankUserDetails.getGender() %></td>
<td><%=bankUserDetails.getAddress()%></td>
<td>
<form action="getupdateDetails">
<input  value=<%=bankUserDetails.getId()%> hidden ="true" name="id">
<button type="submit">Update</button>
</form>
</td>
<td>
<form action="deleteuserbyid"> 
<input  value=<%=bankUserDetails.getId()%> hidden ="true" name="id">
<button type="submit">Delete</button>
</form>
</td>
</tr>
<%} %>
</table>
</center>
</body>
</html>