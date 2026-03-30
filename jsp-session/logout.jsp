<%@ page language="java" contentType="text/html" %>
<%
    session.invalidate();
    response.sendRedirect("login.jsp");
%>
