<%@page import="DAO.DaoMigracion"%>
<%@page contentType="text/html"%>
<%@page import="DAO.DaoMigracion"%> <%@ page session="true"%>
<% 
    DaoMigracion.migracionCompleta();
%>
 <html>
<head>
<title>Solicitud de Curso Registrada - FESAD</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="JavaScript" src="../JSCRIPT/datetimepicker.js"></script>
<link href="../estilos_siss.css" rel="stylesheet" type="text/css">
 <%@include file="googlea.jsp"%> 
</head>
<body>
 <div align="center">
   <%@include file="menu.jsp"%> 
   <br><br>Proceso Finalizado Exitosamente.
 </body>
</html>
