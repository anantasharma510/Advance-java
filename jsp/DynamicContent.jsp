<%@ page language="java" contentType="text/html" %>
<html>
<head>
    <title>Dynamic Content - Prithvi Narayan Campus</title>
</head>
<body>

<h2>Dynamic Content Example</h2>

<%
    String name = "Ananta Sharma";
    int year = 2026;
%>

<p>Name: <%= name %></p>
<p>Current Year: <%= year %></p>

<p>Current Date and Time: <%= new java.util.Date() %></p>

</body>
</html>
