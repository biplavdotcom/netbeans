<%-- 
    Document   : Declarationtagexample
    Created on : 11 Aug 2025, 6:38:23 pm
    Author     : sundippahimlimbu
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Declaration Tag Example</title>
</head>
<body>
<%!
    // Declaration tag: variables and methods declared here are at class level
    String siteName = "My JSP Site";

    public String greetUser(String name) {
        return "Hello, " + name + "! Welcome to " + siteName;
    }
%>

<%
    // Scriptlet tag: executed each time the page is requested
    String username = request.getParameter("user");
    if (username == null) {
        username = "Guest";
    }
%>

<h2><%= greetUser(username) %></h2>

</body>
</html>
