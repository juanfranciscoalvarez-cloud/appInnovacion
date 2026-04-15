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
  String estadoS ="";
 parametro=request.getParameter("estado");
 if(parametro!=null)
     estadoS=parametro;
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
   <span class="menInformativo"><strong>SOLICITUDES REALIZADAS</strong></span><br>
   <br>
 </div>
  <form name="formSolicitarCurso" method="post" action="">
<table width="85%" border="1" align="center" >
     <%
  if ( prog.equals(""))
  {
        programas = fachada.getNombresProgramas();
    %>
 
  <tr>
    <td width="12%" >Programa Académico: </td>
   <td>
 <select name="programa">
     <option value="">[  Seleccione programa  ]</option>
   <%
    for (int i_=0; i_<programas.size();i_++)
    {
        out.print("<option value=\"" + programas.get(i_) );
        if ( programas.get(i_).toString().equals(prog))
            out.print(" selected ");
        out.print( "\">"+programas.get(i_) );
        out.println("</option >");
    }    
     %>
  </select>   
   </td>
  </tr>
  <tr><td align="center" colspan="2">
 <input type="button" name="bbuscar" value="Ver asignaturas" onClick="mostrarCursos(formSolicitarCurso);">
         </td></tr>
<%
  }
  else
  {
     String infoe="";
     //deja programas vacio para que muestre de todos los programas
         if (prog.equals("todas"))
         {    
            prog="";
            if ( estadoS.equals(""))
                infoe="Todas";
            else
                infoe=estadoS;
            out.println("<tr><td colspan=\"16\"><b>LISTA SOLICITUDES: " + infoe+"</b></td></tr>");
         }
         else 
         {
     %>
  
   <input type="hidden" name="programa" value="<%=prog%>">
   <tr><td colspan="1">Programa Académico:</td>
       <td colspan="14"><%=prog%></td>
     </tr> 
     <%
         }
     %>
     <tr><td colspan="16"></td></tr>
     <tr>
         <td colspan="3">NUMERO</td>
         <td>CODIGO ASIG.</td>
         <td>NOMBRE ASIGNATURA</td>
<%
            if (prog.equals(""))
                out.println("<td>PROGRAMA ACADEMICO</td>");
%>         
         <td >GRUPOS</td>
         <td>SOLICITUD</td>
          <td>TODOS LOS GRUPOS</td>
         <td>ESTADO SOLICITUD</td>
         <td>FECHA SOLICITUD</td>
         <td>FECHA ATENCION</td>
         <td>FECHA NOTIFICACION</td>
         <td>ATENDIDO POR</td>
         <td>ID CURSO</td>
         <td>SIRA</td>
     </th></tr>
  <%
  
     //ya hay solicitudes 
     String ruta="http://virtual.uptc.edu.co/moodle_app/ver_datos_curso_grupos.php?idcurso=";
     ArrayList <Solicitud> solicitudes= fachada.getSolicitudes(prog, estadoS);
     Solicitud sol;
     String imgEstado="";
     int m=0;
     for ( m=0; m<solicitudes.size();m++)
     {
         sol = solicitudes.get(m);
         out.println("<tr>");
         out.println("<td><a href=\"verDetalleSolicitud.jsp?idsol=" + sol.getIdSolicitud() +  "\">" +
                 sol.getIdSolicitud() +"</a></td><td>");
         if ( usuarioS_.getRolUsuario().equals("Administrado"))        
             {
                 out.println("<a href=\"atenderSolicitud.jsp?idsol=" +
                         sol.getIdSolicitud() + "\"><img src=\"../IMAGENES/atender.jpg\"></<a>");
            //     out.println(m + "--" + sol.getFechaNotificacion());
                 if ( sol.getFechaNotificacion().equals("") && sol.getEstadoSolicitud().equals("A") )
                    out.println("</td><td><a href=\"notificarSolicitud.jsp?idsol=" +
                         sol.getIdSolicitud() + "\"><img src=\"../IMAGENES/notificar.jpg\"></<a>");
                 else
                     out.println("</td><td>");
             }
         else
        {
          out.println("</td><td>");   
         }
         //para mostrar el ícono
         if (sol.getEstadoSolicitud().equals("S"))
         {
             imgEstado = "<img src=\"../IMAGENES/por_atender.jpg\">";
         }
         else
         {
             if (sol.getEstadoSolicitud().equals("P"))
                 imgEstado = "<img src=\"../IMAGENES/pendiente.jpg\">";
            else
                 if (sol.getEstadoSolicitud().equals("N"))
                    imgEstado = "<img src=\"../IMAGENES/anulada.jpg\">";
                 else
                    imgEstado = "<img src=\"../IMAGENES/lista.jpg\">";
         }    
        out.println("</td>");
         out.println("<td>" + sol.getCodigoAsignatura()+  "</td>");
         out.println("<td>" + sol.getNombreAsignatura()+  "</td>");
            if (prog.equals(""))
                out.println("<td>" + sol.getNombrePrograma() +  "</td>");
         out.println("<td>" + sol.getGrupos() +  "</td>");
         out.println("<td>" + sol.getRestaurar() +  "</td>");
         out.println("<td>" + sol.getTodosLosGrupos()+  "</td>");
         out.println("<td>" + sol.getEstadoSolicitud() +  " " + imgEstado + "</td>");
         out.println("<td>" + sol.getFechaSolicitud() +  "</td>");
         out.println("<td>" + sol.getFechaAtendido() +  "</td>");
          out.println("<td>" + sol.getFechaNotificacion() +  "</td>");
         if (sol.getUsuarioAtendio()==null || sol.getUsuarioAtendio().equals("null"))
         {
             out.println("<td align='center'>N/A</td>");
         }
         else
         {
            out.println("<td>" + sol.getUsuarioAtendio() +  "</td>");
         }
         out.println("<td><a href=\""+ ruta + sol.getIdMoodle()+ "\">"+ sol.getIdMoodle()+  "</a></td>");
         out.println("<td><a href=\"nuevoCursoPrograma.jsp?prog="+ sol.getNombrePrograma()+ "&curso=" +
                            sol.getCodigoAsignatura() + "\">"+ sol.getIdSolicitud()+  "</a></td>");
         out.println("</tr>");
     }
     %>
     <tr><td colspan="16"> Total solicitudes listadas:  <%=m %></td></tr>

  <%
 /*
 * <input type="button" name="bbuscar" value="Ver Solicitudes" onClick="nuevoCurso(formSolicitarCurso);">
 */ 
  %>
     <tr><td colspan="16" align="center">
             <a href="verSolicitudesPrograma.jsp">Ver otro programa</a>
     </tr>
     <%
         }
     %>
</table>
	<BR>
 <%   
//	}
%>
</form>
</body>
</html>
