<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String name = request.getParameter("full_name");
out.print("Hello " + name);

String dob = request.getParameter("dob");
out.print("<br> Date of Birth: " + dob);

String phone = request.getParameter("phone");
out.print("<br> phone: " + phone);

String gender = request.getParameter("gender");
out.print("<br> Gender: " + gender);

String email = request.getParameter("eamil");
out.print("<br> email: " + email);

String address = request.getParameter("address");
out.print("<br> address: " + address);

String medical_conditions = request.getParameter("medical_conditions");
out.print("<br> medical conditions: " + medical_conditions);

String allergies = request.getParameter("allergies");
out.print("<br> allergies: " + allergies);

String Password = request.getParameter("password");
out.print("<br> password: " + Password);
%>
</body>
</html>