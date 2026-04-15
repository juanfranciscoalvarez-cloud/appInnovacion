<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@page import="Modelo.Usuario"%> <%@ page session="true"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
    <head>
        <title>Inicio SCC</title>
        <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
        <link href="../estilos_siss.css" rel="stylesheet" type="text/css">
        <script language="JavaScript" src="../JSCRIPT/validaciones.js"></script>
        <%@include file="googlea.jsp"%> 
    </head>
    <body>
        <%@include file="menu.jsp"%> 
        <div align="center">
        </div>
        <center>BIENVENIDO</center>
        <br><br>
        <br><br>
        A través de este sistema puede ingresar las solicitudes de cursos en el Aula Virtual.
        <br><br>
        Para iniciar, haga clic sobre el enlace de Solicitar Curso en la parte superior.  Una vez seleccione el programa y la asignatura, el sistema 
        le informará si ese grupo ya fue solicitado o no.
        <br><br>
        Si requiere información sobre  la solicitud o realizar algún ajuste, por favor comuníquese con la extensión 2312.
    </body>

</html>
