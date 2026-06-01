<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Add Employee</h1>
    <form method="post" action="addEmployee">
        <p>Enter the name of employee: <input type="text" name="name" autofocus required></p>
        <p>Enter the Salary of employee: <input type="number" name="salary" required></p>
        <button>Submit</button>
    </form>
</body>
</html>