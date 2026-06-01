<%@page import="com.entity.Addtion"%>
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
	<h1>Addition Table</h1>
	<form action="update_addition" method="post">
	<%
		int id = Integer.parseInt(request.getParameter("id"));
		Promodel p = new Promodel(JDBC_Connection.getConnection());
		List<Addtion> al = p.checkkida(id);
		for(Addtion object: al) {
	%>
		<input type="hidden" name="aid" id="id" value="<%= object.getid() %>">
		<p>First Number: <input type="number" name="afn" id="fn" value="<%= object.getfirstnumber() %>" autofocus required></p>
		<p>Second Number: <input type="number" name="asn" id="sn" value="<%= object.getsecondnumber() %>" required></p>
		<% } %>
		<p><button>Submit</button></p>
	</form>
</body>
</html>