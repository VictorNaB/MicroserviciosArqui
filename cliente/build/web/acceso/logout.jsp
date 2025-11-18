<%-- 
    Document   : logout
    Created on : 10/11/2025, 6:41:22 p. m.
    Author     : Pc
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    session.invalidate();
    response.sendRedirect("login.jsp");
%>

