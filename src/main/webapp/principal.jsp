<%@ page import="com.example.daw_lab05.model.entities.Administrador" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<html>
<%
    HttpSession misesion = request.getSession();
    System.out.println(misesion.getAttribute("administrador"));
    if(misesion.getAttribute("administrador")==null) {
        response.sendRedirect("error.jsp");
    } else  {
        Administrador adm = (Administrador) misesion.getAttribute("administrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
    <title>Intranet</title>
</head>
<body>
<jsp:include page="master.jsp"/>

<h2><a href="cursoMain.jsp">Mnatenimiento de Cursos</a></h2>

</body>
<% } %>
</html>
