<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Process Form</title>
</head>
<body>
    <h2>Form Submission Result</h2>

    <% 
        String name = request.getParameter("username");
        String age = request.getParameter("age");
    %>

    <p>Hello, <strong><%= name %></strong>!</p>
    <p>Your age is: <strong><%= age %></strong></p>
</body>
</html>
