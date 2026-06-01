<%@page import="com.entity.EmployeeMCA"%>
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
    <h1>Employee Table Show</h1>    
    	<%
			Promodel p = new Promodel(JDBC_Connection.getConnection());
		%>
		
	<button><a href="9_Add_Employee.jsp">Add New Employee</a></button><br><br>
        
     <table border="1">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Salary</th>
            <th colspan="2">Status</th>
        </tr>
		
		<%
			List<EmployeeMCA> all = p.show();
			for(EmployeeMCA obj: all) {
		%>
        <tr>
            <td><%= obj.getId() %></td>
            <td><%= obj.getName() %></td>
            <td><%= obj.getSalary() %></td>
            <td><a href="10_Update_Employee.jsp?id=<%=obj.getId()%>"><button>Update</button></a></td>
            <td><a href="deleteEmployee?id=<%=obj.getId()%>"><button>Delete</button></a></td>
        </tr>
        
        <% } %>
    </table>
</body>
</html>