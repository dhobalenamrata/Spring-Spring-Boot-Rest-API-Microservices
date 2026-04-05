<%@ page isELIgnored="false"%>
<%@taglib uri="http://www.springframework.org/tags/form"  prefix="frm"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1 align="center">Student Registration Form</h1>
	
	<frm:form action="register" method="post" modelAttribute="stud">
		<table align="center">
			<tr>
				<td>Student number ::</td>
				<td><frm:input path="sno" /></td>
			</tr>			
			<tr>
				<td>Student Name ::</td>
				<td><frm:input path="sname"/></td>
			</tr>
			
			<tr>
				<td>Student Address ::</td>
				<td><frm:input path="sadd" /></td>
			</tr>
			
			<tr>
				<td>Student Average ::</td>
				<td><frm:input path="avg"/></td>
			</tr>
			
			<tr>
				<td> <input type="submit" value="Register"></td>
				<td> <input type="reset" value="cancel"></td>
			</tr>
			
		</table>
		
	</frm:form>
	


</body>
</html>