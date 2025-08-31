<%-- 
    Document   : main
    Created on : 11 Aug 2025, 6:53:19 pm
    Author     : sundippahimlimbu
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file="header.jsp" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    request.setAttribute("name", "John");
%>

<c:if test="${not empty name}">
    <p>Hello, ${name}!</p>
</c:if>
