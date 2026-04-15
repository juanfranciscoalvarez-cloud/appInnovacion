<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@page language="java"  %> 
<%@page import="Control.Utilidades"%>
<html>
<head><title>INICIO DE SESION </title>
 <%@include file="googlea.jsp"%> </head>
<body>
<div align=center>
<link href="../estilos_siss.css" rel="stylesheet" type="text/css">
<p><b>INICIO DE SESION</b></p>
<% 
  String men_= request.getParameter( "men" );
  
 
  session.invalidate();
  
  if ( request.getMethod().equals("POST") )
  {
        request.setAttribute("accion","iniciarSesion"); 
        RequestDispatcher rD_= request.getRequestDispatcher("../Controlador");
        rD_.forward( request, response);
  }
    
    if (men_!=null)
        out.println("<p class=\"menError\">" + men_ + "</p>");
%>
<div align=center>
<form name="startSession" action="iniciarSesion.jsp" method=POST>
<table width="67%" border="0" align="center" class='htabla' >
<tr>
 <td width="46%"><div align="right"><b>USUARIO:</b></td>
<td width="54%">
<input type="text" size=15 maxlength=15 value="" name="login">  </td> </tr>
<tr>
 <td width="46%"><div align="right"><b>CONTRASEÑA:</b></td>
<td width="54%">
<input type="password" size=15 maxlength=15 value="" name="password">  </td> </tr>
<tr>  <td width="54%">&nbsp;</td> 
<td><input type="button" name="Submit" value="Iniciar Sesión" onClick="procesarFormulario()"></td>
</tr></table>
<input type="hidden" value="iniciarSesion" name="accion">
</form><br><br><br>

<script language="JavaScript">
function procesarFormulario(){ 
    message_ = "";
    element_ = document.startSession.login;
    if( element_.value=="") 
    {   
        message_ = " -Identificador de usuario\n";
    }
    element_ = document.startSession.password;
    if(  element_.value=="" ) 
        message_ = message_ + " -Contraseña \n";
    if ( message_ == "" )
    {
        document.startSession.submit();
    }
    else
    {
        alert( "Por favor, ingresar el(los) siguiente(s) dato(s):\n" + message_ );
        i_=0;
        while ( document.startSession[i_++].value!=""){};
        document.startSession[i_-1].focus();
        document.startSession[i_-1].select();
    }
}
</script>
</body>
</html>
