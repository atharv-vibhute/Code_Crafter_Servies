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
    String first_number = request.getParameter("first_number");
    out.print("First Number: " + first_number);

    String second_number = request.getParameter("second_number");
    out.print("<br> Second Number: " + second_number);

    int num1 = Integer.parseInt(first_number);
    int num2 = Integer.parseInt(second_number);
    int num3 = num1 + num2;

    out.print("<br> Addition: " + num3);
    %>
</body>
</html>