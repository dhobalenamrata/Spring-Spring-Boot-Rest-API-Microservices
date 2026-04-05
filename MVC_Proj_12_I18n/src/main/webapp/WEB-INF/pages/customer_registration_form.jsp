<%@ page language="java" isELIgnored="false"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="sp" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
		<h1 style="color:green;text-align:center">
			<sp:message code="registrationpage.title"/>
		</h1>
		
		<h2 align="center">
			<a href="register"><sp:message code=""/></a>
		</h2>
		
		<frm:form modelAttribute="cust">
			<table>
				<tr>
					<td><sp:message code="registrationpage.id"/></td>
					<td><frm:input path="cno"/> </td>
				</tr>
				<tr>
					<td><sp:message code="registrationpage.name"/></td>
					<td><frm:input path="cname"/> </td>
				</tr>
				<tr>
					<td><sp:message code="registrationpage.addr"/></td>
					<td><frm:input path="caddr"/> </td>
				</tr>
				<tr>
					<td><sp:message code="registrationpage.billAmt"/></td>
					<td><frm:input path="billAmt"/> </td>
				</tr>
				<tr>
					<td><input type="submit" value="<sp:message code='registrationpage.submit'/>" /></td>
					<td><input type="reset" value="Cancel"/></td>
				</tr>
			</table>
		</frm:form>
		
		
		
		
		
		<center>
			<a href="?lang=fr_FR">French</a> &nbsp;&nbsp;
			<a href="?lang=de_DE">Germany</a>&nbsp;&nbsp;
			<a href="?lang=hi_IN">Hindi</a>&nbsp;&nbsp;
			<a href="?lang=zh_CN">Chinese</a>&nbsp;&nbsp;
			<a href="?lang=en_US">English</a>
			
		</center>
		
	</body>
</html>






















