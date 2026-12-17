<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
</head>
<body>
	<h2>Edit Employee</h2>

	<form action="${pageContext.request.contextPath}/employees/edit" method="post">
		<input type="hidden" name="id"
			value="<c:out value='${employee.id}'/>" required="required"><br><br>

		Name :
		<input type="text" name="name"
			value="<c:out value='${employee.name}'/>" required="required"><br><br>

		Date of Birth :
		<input type="date" name="dob"
			value="<c:out value='${employee.dob}'/>" required="required"><br><br>

		Position :
		<input type="text" name="position"
			value="<c:out value='${employee.position}'/>" required="required"><br><br>

		Department :
		<select name="departmentId" required="required">
			<option value="">-- Select Department --</option>
			<c:forEach var="dept" items="${departments}">
				<option value="${dept.id}"
					<c:if test="${dept.id == employee.departmentId}">selected="selected"</c:if>>
					<c:out value="${dept.name}" />
				</option>
			</c:forEach>
		</select><br><br>

		<input type="submit" value="Update">
	</form>
</body>
</html>