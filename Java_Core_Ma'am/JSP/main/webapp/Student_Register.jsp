<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	   <h1>Registration</h1>
    <form action="Register" method="post">
        <p>Enter Name: <input type="text" name="name" id="name" autofocus required></p>
        <p>Enter Address: <textarea name="address" id="address" required></textarea></p>
        <p>Enter Password: <input type="password" name="password" id="password" required></p>
        <p><button>Submit</button></p>
    </form>
</body>
</html>