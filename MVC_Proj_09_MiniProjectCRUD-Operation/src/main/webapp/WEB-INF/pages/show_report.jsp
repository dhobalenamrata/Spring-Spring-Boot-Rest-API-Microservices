<%@ page isELIgnored="false" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
		<h1 align="center">Doctors Report Page</h1>
	<c:choose>
		<c:when test="${!empty allDoctors}">
			<table border="1" align="center" bgcolor="yellow">
				<tr bgcolor="grean">
					<th>doctorId</th>
					<th>doctorName</th>
					<th>doctorIncome</th>
					<th>doctorSpecification</th>
				</tr>
				<c:forEach var="doc" items="${allDoctors}">
					<tr>
						<td>${doc.doc_id}</td>
						<td>${doc.doc_name}</td>
						<td>${doc.income}</td>
						<td>${doc.doc_specification}</td>
					</tr>
				</c:forEach>
			</table>
		</c:when>
		<c:otherwise>
			<h1 style="color:red;text-align:center">Record not found</h1>
		</c:otherwise>
	</c:choose>
	
	<br><br>
	<h3 align="center">Back to Home</h3>
	</body>
</html>