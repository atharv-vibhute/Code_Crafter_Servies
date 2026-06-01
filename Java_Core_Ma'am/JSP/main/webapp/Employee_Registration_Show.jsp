<%@page import="com.entity.Employee"%>
<%@page import="java.util.List"%>
<%@page import="model.Promodel"%>
<%@page import="com.connection.JDBC_Connection"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	   <h1>Employee Table</h1>
    <form>
        <table border="1">
            <tr>
                <th>Employee ID</th>
                <th>Employee Name</th>
                <th>Employee Salary</th>
                <th>Status</th>
            </tr>
			
			<%
				Promodel p = new Promodel(JDBC_Connection.getConnection());
				List<Employee> ae = p.arecord();
				for(Employee object: ae) {
			%>
            <tr>
                <td><%= object.getid() %></td>
                <td><%= object.getname() %></td>
                <td><%= object.getsalary() %></td>
                 <td>
                <button><a href="update.jsp?id=<%=object.getid() %>">Update</a></button>
                <button><a href="delete?id=<%=object.getid() %>">Delete</a></button>
            </td>
            </tr>
			<% } %>
           
        </table>
    </form>
</body>
</html>