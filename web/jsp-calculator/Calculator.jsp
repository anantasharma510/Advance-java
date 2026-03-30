<%@ page language="java" contentType="text/html" %>
<html>
<head><title>JSP Calculator</title></head>
<body>
<h2>Addition and Multiplication</h2>
<form method="post">
    Enter First Number:  <input type="text" name="n1"><br><br>
    Enter Second Number: <input type="text" name="n2"><br><br>
    <input type="submit" value="Calculate">
</form>

<%
    String a = request.getParameter("n1");
    String b = request.getParameter("n2");
    if (a != null && b != null) {
        int n1 = Integer.parseInt(a);
        int n2 = Integer.parseInt(b);
        int sum = n1 + n2;
        int mul = n1 * n2;
%>
<h3>Sum = <%= sum %></h3>
<h3>Multiplication = <%= mul %></h3>
<% } %>

</body>
</html>
