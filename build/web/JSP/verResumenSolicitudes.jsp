<%@page contentType="text/html"%>
<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<% 
    Vector listaCita=null;
    Fachada fachada=null;
    fachada=new Fachada();
    int i=0;
    Object objUs =request.getSession().getAttribute("usuarioActual");
    Usuario usuarioS_=null;
    if (objUs!=null)
        usuarioS_=(Usuario)objUs;    
    
     HttpSession sesion= request.getSession();
  Vector programas;
 String parametro=request.getParameter("prog");
 String prog="";
 if(parametro!=null)
     prog=parametro;

 
%>
<html>
<head>
<title>Solicitar Curso - FESAD</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="JavaScript"> 
function mostrarCursos(formulario){
    if(formulario.programa.options[formulario.programa.selectedIndex].value)
    {
        document.location.href="verSolicitudesPrograma.jsp?prog="+formulario.programa.options[formulario.programa.selectedIndex].value;
    }
}

</script>
<script language="JavaScript" src="../JSCRIPT/datetimepicker.js"></script>
<link href="../estilos_siss.css" rel="stylesheet" type="text/css">
 <%@include file="googlea.jsp"%> 
</head>
<body>
 <div align="center">
   <%@include file="menu.jsp"%> 
   <br>
   <span class="menInformativo"><strong>RESUMEN SOLICITUDES EN EL SISTEMA</strong></span><br>
   <br>
 </div>
<table width="70%" border="0" align="center" >
     <tr>
         <td>PROGRAMA</td>
         <td>ESTADO</td>
         <td>CANT.</td>
     </tr>
  <%
    String tempN_="";
     //ya hay solicitudes 
     ArrayList <Solicitud> solicitudes= fachada.getTotalSolicitudes(prog, "");
     Solicitud sol;
     int m=0;
     for ( m=0; m<solicitudes.size();m++)
     {
         sol = solicitudes.get(m);
         out.println("<tr>");
         out.println("<td>");
         //out.println(tempN_ + "-"+ sol.getNombrePrograma());
         if ( !tempN_.equals(sol.getNombrePrograma()))
                     {    
            out.println("<a href=\"verSolicitudesPrograma.jsp?prog=" + sol.getNombrePrograma() +  "\">" +
                 sol.getNombrePrograma() +"</a>");
         tempN_=sol.getNombrePrograma();
                 }
        else
        {    
             
        }    
        out.println("</td>");
         out.println("<td>" +"<a href=\"verSolicitudesPrograma.jsp?prog=" + sol.getNombrePrograma() + 
                   "&estado=" + sol.getEstadoSolicitud()+"\">"
                   + sol.getEstadoSolicitud()+  "</td>");
         out.println("<td>" + sol.getNumSolicitudes()+  "</td>");
         out.println("</tr>");
     }
     %>
     <tr><td colspan="3"> <br>Total registros en lista:  <%=m %></td></tr>

  <%
 /*
 * <input type="button" name="bbuscar" value="Ver Solicitudes" onClick="nuevoCurso(formSolicitarCurso);">
 */ 
  %>

     <%
      //   }
     %>
</table>
	<BR>
 <%   
//	}
%>
</form>
</body>
</html>
