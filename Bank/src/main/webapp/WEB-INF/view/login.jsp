<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bank Register</title>
</head>
<body>
<form action="bank" method="post">
<table>
<tr>
<td>
Account Holder Name:<input type="text" placeholder="Enter Account Holder Name" name="name">
</td>
</tr>

<tr>
<td>
Email:<input type="email" placeholder="Enter Email" name="email">
</td>
</tr>

<tr>
<td>
Mobile:<input type="number" placeholder="Enter Mobile Num" name="mobile">
</td>
</tr>

<tr>
<td>
Account Type:<input type="text" placeholder="Enter Account Type" name="type">
</td>
</tr>

<tr>
<td>
Deposit:<input type="number" placeholder="Enter Name" name="deposit">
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