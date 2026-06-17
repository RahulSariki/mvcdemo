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
<h1> Success Page</h1>
<%
if(request.getAttribute("user")!=null){
	User user=(User)request.getAttribute("user");
%>
<h2> User with EmailId: <%=user.getEmailId() %> Registered Successfully</h2>
<%}
%>
</body>
</html>