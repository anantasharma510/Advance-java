<%@ page language="java" contentType="text/html" %>
<%
    String user = request.getParameter("uname");
    session.setAttribute("username", user);
%>
<html>
<body>
<h2>Welcome</h2>
<h3>Hello, <%= session.getAttribute("username") %></h3>
<br>
<a href="logout.jsp">Logout</a>
</body>
</html>
