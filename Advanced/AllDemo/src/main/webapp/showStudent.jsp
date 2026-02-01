<%@page import="com.alldemo.web.model.Student"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body bgcolor="cyan">
 <%
  Student s1 = (Student)request.getAttribute("Student");
  out.println(s1);
 %>
</body>
</html>