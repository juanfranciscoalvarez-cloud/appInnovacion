<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@ page session="true"%>
<link href="../estilos_siss.css" rel="stylesheet" type="text/css">
<html>
<head><title>Cambio de Clave de Usuario</title>
 <%@include file="googlea.jsp"%> </head>
<body>

<%@include file="menu.jsp"%> 

<div align="center" class='htitulo'>CAMBIO DE CLAVE DE USUARIO</div><BR>
<%
    if ( request.getAttribute("Message")!=null    )
    {
%>      <font color="#CC3300"><b><%= request.getAttribute("Message")%></b></font>
<% }%>
<div align=center>
<form name="changePassword" action="controlador" method=POST>
<table width="67%" border="0">
<tr>
 <td width="46%"><div align="right"><b>CLAVE ANTERIOR:</b></td>
<td width="54%">
<input type="password" size=20 value="" name="antiguo_password">  </td> </tr>
<tr>
 <td width="46%"><div align="right"><b>NUEVA CLAVE:</b></td>
<td width="54%">
<input type="password" size=20 value="" name="nuevo_password">  </td> </tr>
<tr>
 <td width="46%"><div align="right"><b>CONFIRMACION NUEVA CLAVE:</b></td>
<td width="54%">
<input type="password" size=20 value="" name="nuevo_password2">  </td> </tr>

<tr>  <td width="54%">&nbsp;</td> 
<td><input type="button" name="Submit" value="Cambiar Clave" onClick="procesarFormulario()"></td>
</tr></table>
<input type="hidden" value="cambiar_clave" name="operation">
</form><br><br><br>

<script type="text/javascript">
    document.changePassword.antiguo_password.focus();
</script>
<script language="JavaScript">
function procesarFormulario(){ 
    message_ = "";
    element_ = document.changePassword.antiguo_password;
    if(  element_.value=="" ) 
        message_ = message_ + " -Contraseña anterior\n";
    element_ = document.changePassword.nuevo_password;
    if(  element_.value=="" ) 
        message_ = message_ + " -Contraseña nueva.\n";
    element_ = document.changePassword.nuevo_password2;
    if(  element_.value=="" ) 
        message_ = message_ + " -Confirmación contraseña nueva \n";
    if ( document.changePassword.antiguo_password.value == document.changePassword.nuevo_password.value )
    {
        message_ = "La contraseña anterior y la nueva no pueden ser iguales!, por favor cambie la nueva clave." ;
        document.changePassword.nuevo_password.focus();
    }
    if ( document.changePassword.nuevo_password2.value != document.changePassword.nuevo_password.value )
    {
        message_ = "La contraseña nueva y la confirmación no conciden!, por favor digítelas nuevamente." ;
        document.changePassword.nuevo_password.focus();
    }
    if ( message_ == "")
    {
        document.changePassword.submit();
    }
    else
    {
        alert( "Por favor, ingresar el(los) siguiente(s) dato(s):\n" + message_ );
        i_=0;
        while ( document.changePassword[i_++].value!="" && i_<3){};
        document.changePassword[i_-1].focus();
     //   document.changePassword[i_-1].select();
    }
}
</script>
</body>
</html>