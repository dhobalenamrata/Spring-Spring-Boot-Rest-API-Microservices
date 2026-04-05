<%@ page isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
		<h1 align="center">Showing Collection object</h1>
	<c:choose>
		<c:when test="${!empty myList}">
			<table border="1" bgcolor="cyan" align="center">
				<tr>
					<th>empId</th>
					<th>Name</th>
					<th>Salary</th>
				</tr>
				<c:forEach var="emp" items="${myList}">
					<tr>
						<td>${emp.eId}</td>
						<td>${emp.name}</td>
						<td>${emp.salary}</td>
					</tr>				
				</c:forEach>
			</table>
		</c:when>
	</c:choose>
	<c:otherwise>
		<h2 style="color:red;text-align:center">Employee not found</h2>
	</c:otherwise>
	
	
	</body>
</html>