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
   margin:0;
   padding:0;
   box-sizing:border-box;
}
body{
     background-color:black;
     margin-top:200px;
}
.container{
    border:1px solid ;
    background-color:#fff;
    padding:40px 30px;
    width:300px;
    border-radius:10px;
    text-aligin:center;

}
h2{
   color:blue;
   margin-botton:20px;
}
input{
    width:100%;
    padding:8px 10px;
    border-radius:4px;
    margin-bottom:15px;
    margin-top:30px;
}
button{ 
     width:100%;
     padding:10px;
     border-radius:4px;
     background-color:green;
     color:white;
     boder:none;
     cursor:pointer;
     font-size:15px;
}
</style>
<body>
<center>

<div class="container">
<h2>AdminLogin</h2>
<form action="adminloginrequest">
<input placeholder="Enter the admin Id" name="id"><br>
<button type="submit">Login</button>
</form>
</div>
<% String msg=(String)request.getAttribute("adminexceptionmsg"); %>
<%if(msg!=null){ %>
<%=msg %>
<%} %>
</center>
</body>
</html>