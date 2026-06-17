<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ page import="com.mvc.model.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1> User Registration</h1>
<form method="post" action="UserController">
<table>
<tr>
<td><label for="emailId"> EmailId</label></td>
<td><input type="email" maxlength="20" required="required"
name="emailId" id="emailId"></td>
</tr>
<tr>
<td><label for="username"> UserName</label></td>
<td><input type="text" maxlength="20" required="required"
name="username" id="username"></td>
</tr>
<tr>
<td><label for="pass"> Password</label></td>
<td><input type="password" maxlength="20" required="required"
name="password" id="pass"></td>
</tr>
<tr>
<td><input type="reset" value="Clear"></td>
<td><input type="submit" value="Register"></td>
</table>
</form>

<%
if(request.getAttribute("errMsg")!=null){
	String errMsg=request.getAttribute("errMsg").toString();
%>
<h2 class="error">  <%=errMsg %></h2>
<%}
%>
</body>
</html>