<%@ page language="java" isELIgnored="false"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="sp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
	
		<h1 style="color:green;text-align:center">
			<sp:message code="homepage.title"/>
		</h1>
		
		<h2 align="center">
			<a href="register"><sp:message code="homepage.link"/></a>
		</h2>
		
		<center>
			<a href="?lang=fr_FR">French</a> &nbsp;&nbsp;
			<a href="?lang=de_DE">Germany</a>&nbsp;&nbsp;
			<a href="?lang=hi_IN">Hindi</a>&nbsp;&nbsp;
			<a href="?lang=zh_CN">Chinese</a>&nbsp;&nbsp;
			<a href="?lang=en_US">English</a>			
			<br><br>
			<!-- Set current locale -->
			<b>Current active locale :: ${pageContext.response.locale}</b><br>
			
			<!-- Format date & time -->
			<fmt:setLocale value="${pageContext.response.locale}"  /> 
			<!--<fmt:formatDate var="fdate" value="${sysDate}" type="date" dateStyle="FULL"/>-->
			<fmt:formatDate var="fdate" value="${sysDate}" type="date" dateStyle="MEDIUM"/>
			<!--<fmt:formatDate var="ftime" value="${sysDate}" type="time" dateStyle="FULL"/>-->
			<fmt:formatDate var="ftime" value="${sysDate}" type="time" dateStyle="SHORT"/>
			<fmt:formatDate var="fdatetime" value="${sysDate}" type="both" dateStyle="LONG"/>
			
			<!-- Fromat number -->
			<fmt:formatNumber var="fnumber" value="${distance}" type="NUMBER" />
			<fmt:formatNumber var="fcurrency" value="${price}" type="CURRENCY" />
			<fmt:formatNumber var="favg" value="${percentage}" type="PERCENT" />
			
			
			<b>Formated date :: ${fdate}</b><br>
			<b>Formated time:: ${ftime}</b><br>
			<b>Formated active locale :: ${fdatetime}</b><br><br>
			
			<b>Formated Number :: ${fnumber}</b><br>
			<b>Formated Currency :: ${fcurrency}</b><br>
			<b>Formated Average :: ${favg}</b><br>
			
		</center>
		
		
	</body>
</html>






















