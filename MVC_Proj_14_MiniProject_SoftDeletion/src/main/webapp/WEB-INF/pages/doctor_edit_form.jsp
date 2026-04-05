<%@ page isELIgnored="false"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Register Form</title>
	</head>
	<body>
		<h1 align="center">Edit Doctor Form</h1>
		
		<frm:form modelAttribute="doctor">
			<table align="center" bgcolor="cyan">
				<tr>
					<td>Doctor Id :</td>
					<td><frm:input type="text" path="doc_id" readonly="true" /> </td>
				</tr>
				<tr>
				<tr>
					<td>Doctor Name :</td>
					<td><frm:input type="text" path="doc_name" /> </td>
				</tr>
				<tr>
					<td>Doctor Income :</td>
					<td><frm:input type="text" path="income" /> </td>
				</tr>
				<tr>
					<td>Doctor Specification :</td>
					<td><frm:input type="text" path="doc_specification" /> </td>
				</tr>
				<tr>
					<td><input type="submit" value="Edit Doctor"/></td>
					<td><input type="reset" value="Cancel" /> </td>
				</tr>
			</table>
		</frm:form>		
		
		
	</body>
</html>