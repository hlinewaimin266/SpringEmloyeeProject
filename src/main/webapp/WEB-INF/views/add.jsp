<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Add Employee</title>

<style>

/* General */
* {
	box-sizing: border-box;
}

body {
	font-family: Arial, sans-serif;
	background: rgb(64, 128, 128) 7;
	background-image: url('') margin: 0;
	padding: 40px 20px;
}

/* Form Container */
.container {
	width: 100%;
	max-width: 550px;
	margin: 40px auto;
	background: white;
	padding: 35px;
	border-radius: 15px;
	box-shadow: 0 5px 25px rgba(0, 0, 0, 0.08);
}

/* Heading */
h2 {
	text-align: center;
	color: #1e293b;
	font-size: 27px;
	margin-bottom: 30px;
	padding-bottom: 15px;
	border-bottom: 3px solid #2563eb;
}

/* Labels */
label {
	display: block;
	color: #334155;
	font-size: 15px;
	font-weight: bold;
	margin-bottom: 9px;
}

/* Input Fields */
input[type="text"], input[type="date"] {
	width: 100%;
	padding: 13px;
	margin-bottom: 22px;
	border: 1px solid #cbd5e1;
	border-radius: 7px;
	font-size: 15px;
	outline: none;
	background: #f8fafc;
	transition: 0.3s;
}

/* Input Focus */
input:focus {
	border-color: #2563eb;
	background: white;
	box-shadow: 0 0 5px rgba(37, 99, 235, 0.2);
}

/* Submit Button */
input[type="submit"] {
	width: 100%;
	padding: 14px;
	background: rgb(0, 0, 128);
	color: rgb(128, 0, 0);
	border: none;
	border-radius: 7px;
	font-size: 16px;
	font-weight: bold;
	cursor: pointer;
	transition: 0.3s;
}

/* Button Hover */
input[type="submit"]:hover {
	background: rgb(255, 0, 0);
}

/* Responsive */
@media screen and (max-width: 600px) {
	body {
		padding: 15px;
	}
	.container {
		padding: 25px 20px;
		margin: 20px auto;
	}
	h2 {
		font-size: 23px;
	}
}
</style>

</head>

<body>

	<div class="container">

		<h2>Add New Employee</h2>

		<form action="" method="post">

			<label>Name :</label> <input type="text" name="name"
				placeholder="Enter employee name" required> <label>
				Date of Birth :</label> <input type="date" name="dob" required> <label>
				
				Position:</label> <input type="text" name="position"
				placeholder="Enter employee position" required> 
			
				Department: <select name="departmentId" required>
				<option value="">-- Select Department --</option>

				<c:forEach var="dep" items="${departments}">
					<option value="${dep.id}">${dep.name}</option>
				</c:forEach>
			</select> 
			<input type="submit" value="Add Employee">

		</form>

	</div>

</body>
</html>