<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
<style type="text/css">
body {
    font-family: Arial, sans-serif;
    background-color: #e6f2ff;
    text-align: center;
    padding-top: 100px;
  }

.container {
    background-color: #ffffff;
    display: inline-block;
    padding: 40px;
    border-radius: 12px;
    box-shadow: 0 0 12px rgba(0,0,0,0.1);
  }

</style>
</head>
<body>
<div class="container">

<h3> Welcome to the Home page </h3>
<br>
<p>We reached our destination.After successful login </p>
<br>
<%
out.println(request.getSession().getAttribute("username"));
%>
</div>

</body>
</html>