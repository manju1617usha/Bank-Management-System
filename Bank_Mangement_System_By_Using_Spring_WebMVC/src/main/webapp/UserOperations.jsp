<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
*{
padding:0;
margin:0;
box-sizing:border-box;
}
.container{
border:1px solid;
height:400px;
width:450px;
margin:auto;
}
form input{
padding:6px 15px;
margin-top:3px;
background-color:"blue";
}
</style>
<body>
<center>
<h1>Bank Opertions</h1>
<div class="container">
<form action="creditPage">
<input type="submit" value="credit"><br>
</form>
<form action="DebitPage">
<input type="submit" value="Debit"><br>
</form>
<form action="checkBalance">
<input type="submit" value="CheckBalancee"><br>
</form>
<form action="CheckStatementPage">
<input type="submit" value="CheckStatement"><br>
</form>
<form action="ChangePinPage">
<input type="submit" value="Change PIN"><br>
</form>
<form action="closeAccountPage">
<input type="submit" type="CloseAccount">
</form>
</div>
</center>
</body>
</html>