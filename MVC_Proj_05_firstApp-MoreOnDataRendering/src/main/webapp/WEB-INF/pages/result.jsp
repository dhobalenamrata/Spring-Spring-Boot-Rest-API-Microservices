<%@page isELIgnored="false" import="com.nit.model.*, java.util.List"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<h1 style="color:red; text-align:center">Result Page(result.jsp)</h1>
	<br>
	<b>Model Attribute values are ::</b>
	<br><br>
	<i>Nick Names:: </i> <br>
	<c:if test="${!empty nickNames}">
		<c:forEach var="name" items="${nickNames}">
			<br> ${name} 
		</c:forEach>
	</c:if>
	<br><br>
	<i>Friends :: </i> <br>
	<c:if test="${!empty friends}">
		<c:forEach var="fr" items="${friends}">
			<br> ${fr} 
		</c:forEach>
	</c:if>
	<br><br>
	
	<i>Phone numbers :: </i> <br>
	<c:if test="${!empty phones}">
		<c:forEach var="phn" items="${phones}">
			<br> ${phn} 
		</c:forEach>
	</c:if>
	<br><br>
	
	<i>Id details :: </i> <br>
	<c:if test="${!empty idDetails}">
		<c:forEach var="id" items="${idDetails}">
			<br> ${id.key} &nbsp;&nbsp; ${id.value} 
		</c:forEach>
	</c:if>
	<br><br>
	<p>------------------------------------------------------</p>
	<br><br>
	<b>Model Attribute Values are :: </b>
	<br>
	<b>Model class Data ::- ${custData}</b>
	<br>
	<c:if test="${! empty custData}">
		<b>Model class Data ::: ${custData}</b>
	</c:if>
	<br>
	<c:if test="${!empty custData}">
		<b>Model class Data :::: ${custData.cno} &nbsp;&nbsp;${custData.cname} &nbsp;&nbsp;${custData.caddress} &nbsp;&nbsp; ${custData.billAmt}</b>
	</c:if>
	<p>------------------------------------------------------</p>
	
	<b>Model Attribute Values are :: </b>
	<br>
	<b>List of model class objects :: ${custList}</b>
	<br>
	
	<c:if test="${! empty custList}">
		<b>List of model class objects :: ${custList}</b>
		<br>
	</c:if>
	
	<br>
	
	<c:choose>
		<c:when test="${! empty custList}">
			<table border="1" bgcolor="yellow" align="center">
				<tr>
					<th><p>cno</p></th>
					<th><p>cname</p></th>
					<th><p>caddr</p></th>
					<th><p>Bill Amt</p></th>					
				</tr>
				
				<c:forEach var="obj" items="${custList}">
					<tr>
						<td>${obj.cno}</td>
						<td>${obj.cname}</td>
						<td>${obj.caddr}</td>
						<td>${obj.billAmt}</td>
					</tr>
				</c:forEach>
			</table>		
		</c:when>
		
		<c:otherwise>
			<h1 style="color:red;text-align:center">Data not available</h1>
		</c:otherwise>
	
	</c:choose>
	
	
	
	
	
	
	
<%-- <%@ page import="java.util.Arrays" %>
<%@ page isELIgnored="false" %>
		
		<h1 style="color:red; text-align:center">Result Page(result.jsp)</h1>
		
		
		<br>
		<b>Model Attribute values are ::</b>
		<br><br>
		<i>Nick names :: <%=Arrays.toString(((String[])request.getAttribute("nickNames"))) %> </i>
		<br>
		<i>Friends :: ${friends}</i><br>
		<i>Phones :: ${phones}</i><br>
		<i>Id details:: ${friends}</i><br>
		
		<a href="./">back to Home</a>
 --%>	