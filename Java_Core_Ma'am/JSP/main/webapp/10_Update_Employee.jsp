<%@page import="com.entity.EmployeeMCA"%>
<%@page import="java.util.List"%>
<%@page import="com.connection.JDBC_Connection"%>
<%@page import="model.Promodel"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Update Employee</h1>
	<form method="post" action="updateEmployee">
		<%
			int id = Integer.parseInt(request.getParameter("id"));
			Promodel p = new Promodel(JDBC_Connection.getConnection());
			List<EmployeeMCA> all = p.checkEmployeeId(id);
			for(EmployeeMCA obj: all) {
		%>
		<input type="hidden" name="id" value="<%=obj.getId() %>">
		<p>Update employee name: <input type="text" name="name" value="<%=obj.getName() %>" autofocus required></p>
		<p>Update employee salary: <input type="number" name="salary" value="<%=obj.getSalary() %>" required></p>
		<button>Submit</button>
		
		<% } %>
	</form>
</body>
</html>