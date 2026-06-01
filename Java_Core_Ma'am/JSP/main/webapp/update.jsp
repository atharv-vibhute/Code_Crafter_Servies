<%@page import="com.entity.Employee"%>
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
 <h1> Update Registration</h1>
    <form action="update" method="post">
    <%
    int id=Integer.parseInt(request.getParameter("id"));
    Promodel p = new Promodel(JDBC_Connection.getConnection());
	List<Employee> ae = p.checkid(id);
	for(Employee o: ae) {   
    %>
    <input type="hidden" name="id" id="name" value="<%=o.getid() %>">	
        <p>Enter Name: <input type="text" name="name" id="name" value="<%=o.getname() %>" autofocus required></p>
        <p>Enter Salary: <input type="number" name="salary" id="salary" value="<%=o.getsalary() %>" required></p>
        <p><button>Submit</button></p>
        
        <%
	}
        %>
    </form>
</body>
</html>