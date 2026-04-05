<%@ page isELIgnored="false"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="c" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Result Page</title>
</head>
<body>
	<h1 style="color:red;text-align:center">Employee's Report Page</h1>
	
	<c:choose>
		<c:when test="${! empty allEmployees}">
			<table border="1" bgColor="yellow" align="center">
				<tr bgcolor="green">
					<th>Employee Id</th>
					<th>Employee Name</th>
					<th>Employee Designation</th>
					<th>Employee Salary</th>
					<th>Employee Dept. No</th>
				</tr>
				
				<c:forEach var="emp" items="${allEmployees}">
					<tr>
						<td>${emp.id}</td>
						<td>${emp.name}</td>
						<td>${emp.designation}</td>
						<td>${emp.salary}</td>
						<td>${emp.deptno}</td>
					</tr>				
				</c:forEach>
			</table>
		</c:when>	
		
		<c:otherwise>
			<h1 style="color:red;text-align:center">Record not available</h1>
		</c:otherwise>		
	</c:choose>
	
	<h2 align="center"><a href="/">Back To Home</a></h2>
	
	
	
	
	
</body>
</html>