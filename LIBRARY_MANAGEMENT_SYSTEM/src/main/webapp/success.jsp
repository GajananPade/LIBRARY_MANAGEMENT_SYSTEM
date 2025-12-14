<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center><h2 style ="color:red">LIBRARY MANAGEMENT SYSTEM</h2></center>
<center><H3 style="color:green">USER <%= session.getAttribute("status") %>   Status </H3></center>
 <center><H3 style="color:blue">USER <%= session.getAttribute("status") %>    Succesfully </H3></center>
 
<h3 align="center"><a href="./index.jsp">Login Form</a></h3>
</body>
</html>