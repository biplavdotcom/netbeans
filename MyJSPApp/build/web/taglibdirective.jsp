<%-- 
    Document   : taglibdirective
    Created on : 11 Aug 2025, 7:00:23 pm
    Author     : sundippahimlimbu
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    request.setAttribute("username", "John Doe");
    request.setAttribute("isLoggedIn", true);
%>

<html>
<head>
    <title>Tag Library Example</title>
</head>
<body>

<h2>Welcome Page</h2>

<!-- Conditional rendering using JSTL -->
<c:if test="${isLoggedIn}">
    <p>Hello, ${username}!</p>
</c:if>

<!-- Loop example using JSTL -->
<c:forEach var="i" begin="1" end="5">
    <p>Number: ${i}</p>
</c:forEach>

</body>
</html>
