<%-- 
    Document   : panel
    Created on : 8/04/2026, 12:05:52 p. m.
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            if(session.getAttribute("usuario") == null) {
               response.sendRedirect("index.html");
               return;
            }
        %>
        <h1>Bienvenido a CiberStore</h1>
    </body>
</html>
