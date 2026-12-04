<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student</title>
</head>
<body>
<form action="student" method="post">
<table>
<tr>
<td>
Id:<input type="number" placeholder="Enter Id" name="id">
</td>
</tr>

<tr>
<td>
Name:<input type="text" placeholder="Enter Name" name="name">
</td>
</tr>

<tr>
<td>
Email:<input type="email" placeholder="Enter Email" name="email">
</td>
</tr>

<tr>
<td>
Marks:<input type="number" placeholder="Enter Marks" name="marks">
</td>
</tr>

<tr>
<td>
<input type="submit" value="register">
</td>
</tr>

</table>
</form>
</body>
</html>