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
					<tr bgcolor="green">
						<th>doctorId</th>
						<th>doctorName</th>
						<th>doctorIncome</th>
						<th>doctorSpecification</th>
						<th>Operations</th>
					</tr>
					<c:forEach var="doc" items="${allDoctors}">
						<tr>
							<td>${doc.doc_id}</td>
							<td>${doc.doc_name}</td>
							<td>${doc.income}</td>
							<td>${doc.doc_specification}</td>
							<td>
								<a href="edit?no=${doc.doc_id}">edit</a>
								&nbsp;&nbsp;
								<a href="delete?no=${doc.doc_id}" onclick="return confirm('Are u sure u want to delete this record ?')" >delete</a>
							</td>
						</tr>
					</c:forEach>
				</table>
			</c:when>
			<c:otherwise>
				<h1 style="color:red;text-align:center">Record not found</h1>
			</c:otherwise>
		</c:choose>
		<c:if test="${!empty resultMsg}">
			<h1 style="color: green;text-align:center">${resultMsg}</h1>
		</c:if>	
		<h3 align="center"><a href="register">Register Doctor</a></h3>
		
		<h3 align="center"><a href="./">Back to Home</a></h3>
	</body>
</html>