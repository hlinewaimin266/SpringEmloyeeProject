<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Managment</title>

<style>

/* General */
* {
    box-sizing: border-box;
}

body {
    font-family: Arial, sans-serif;
    background: #eef2f7;
    margin: 0;
    padding: 40px 20px;
}

/* Container */
.container {
    max-width: 1100px;
    margin: 30px auto;
    padding: 30px;
    background: #ffffff;
    border-radius: 15px;
    box-shadow: 0 5px 25px rgba(0,0,0,0.08);
}

/* Heading */
h2 {
    color: #1e293b;
    font-size: 28px;
    text-align: center;
    margin-bottom: 30px;
    padding-bottom: 15px;
    border-bottom: 3px solid #2563eb;
}

/* Table */
table {
    width: 100%;
    border-collapse: collapse;
    background: white;
    overflow: hidden;
    border-radius: 10px;
}

/* Table Header */
th {
    background: #2563eb;
    color: white;
    padding: 17px 12px;
    font-size: 15px;
    font-weight: bold;
    text-align: center;
}

/* Table Data */
td {
    padding: 16px 12px;
    text-align: center;
    color: #334155;
    font-size: 14px;
    border-bottom: 1px solid #e2e8f0;
}

/* Alternate Colors */
tr:nth-child(even) {
    background: #f1f5f9;
}

/* Hover Effect */
tbody tr:hover,
table tr:not(:first-child):hover {
    background: #dbeafe;
    transition: 0.3s;
}

/* Action Buttons */
td a {
    display: inline-block;
    text-decoration: none;
    padding: 8px 15px;
    margin: 3px;
    border-radius: 6px;
    color: white;
    font-size: 13px;
    font-weight: bold;
    transition: 0.3s;
}

/* Edit Button */
td a:first-child {
    background: #16a34a;
}

td a:first-child:hover {
    background: #15803d;
}

/* Delete Button */
td a:last-child {
    background: #dc2626;
}

td a:last-child:hover {
    background: #991b1b;
}

/* Responsive */
@media (max-width: 768px) {
    body {
        padding: 10px;
    }

    .container {
        padding: 15px;
        overflow-x: auto;
    }

    table {
        min-width: 650px;
    }

    h2 {
        font-size: 22px;
    }
}

</style>

</head>
<body>

<div class="container">
<h2>Employee Managment</h2>
	<table>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>DOB</th>
			<th>Position</th>
			<th>Department</th>
			<th>Action</th>
		</tr>
		<c:forEach var="emp" items="${employees}">
			<tr>
				<td>${emp.id}</td>
				<td>${emp.name}</td>
				<td>${emp.dob}</td>
				<td>${emp.position}</td>
				<td>${emp.department}</td>
				<td><a
					href="${pageContext.request.contextPath}/ListServlet?id=${emp.id}">Edit</a>
					
				<td><a
					href="${pageContext.request.contextPath}/EditServlet?id=${emp.id}">Edit</a>
					<a
					href="${pageContext.request.contextPath}/DeleteServlet?id=${emp.id}">Delete</a>
				</td>
			</tr>
		</c:forEach>
	</table>
	
</div>
</body>
</html>