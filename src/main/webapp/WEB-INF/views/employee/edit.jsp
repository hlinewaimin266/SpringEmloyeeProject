<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/EditServlet" method="post">
		<input type="hidden" name="id"
			value='<c:out value="${emp.id}"></c:out>' required="required"><br>
		Name : <input type="text" name="name"
			value='<c:out value="${emp.name}"></c:out>' required="required"><br>
		Date of Brith: <input type="date" name="dob"><br>
		Position : <input type="text" name="position"
			value='<c:out value="${emp.position}"></c:out>' required="required"><br>
		Department : <input type="text" name="department"
			value='<c:out value="${emp.department}"></c:out>' required="required"><br>

		<input type="submit" value="Update">
	</form>
</body>
</html>