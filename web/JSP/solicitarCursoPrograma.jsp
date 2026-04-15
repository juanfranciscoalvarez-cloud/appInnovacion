<%@page contentType="text/html"%>
<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<% 
    Vector listaCita=null;
    Fachada fachada=null;
    fachada=new Fachada();
    int i=0;

     HttpSession sesion= request.getSession();
  Vector programas;
 String parametro=request.getParameter("prog");
 String prog="";
 if(parametro!=null)
     prog=parametro;
%>
<html>
<head>
<title>Solicitar Curso - Facultad de Estudios a Distancia - FESAD</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="JavaScript"> 
function mostrarCursos(formulario){
    if(formulario.programa.options[formulario.programa.selectedIndex].value)
    {
        document.location.href="solicitarCursoPrograma.jsp?prog="+formulario.programa.options[formulario.programa.selectedIndex].value;
    }
}
function nuevoCurso(formulario){
    if(formulario.programa.value && 
    formulario.curso.options[formulario.curso.selectedIndex].value )
    {
        document.location.href="nuevoCursoPrograma.jsp?prog="+formulario.programa.value+
                "&curso="+formulario.curso.options[formulario.curso.selectedIndex].value;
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
   <span class="menInformativo"><strong>SOLICITUD DE CURSO - FESAD</strong></span><br>
   <br>
 </div>
  <form name="formSolicitarCurso" method="post" action="">
<table width="70%" border="0" align="center" >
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
     Vector cursos  = fachada.getAsignaturasConEstudiantes(prog);
               
     %>
  <input type="hidden" name="programa" value="<%=prog%>">
     <tr><td>Programa Académico:</td>
         <td><%=prog%></td>
     </tr>
     <tr><td>Asignatura</td>
         <td>    
   <select name="curso">
     <option value="">[  Seleccione Asignatura ]</option>
     <%
      Asignatura asig;
      for (int i_=0; i_<cursos.size();i_++)
      {
        asig = (Asignatura)cursos.get(i_);
      
        out.print("<option value=\"" + asig.getNroAsignatura() );
        out.print( "\">"+ asig.getNombreAsignatura() + " - " +
                    asig.getNroAsignatura() );
        out.println("</option >");
      }
     %>
   </select> 
 </td></tr>
     <tr><td colspan="2" align="center">
 <input type="button" name="bbuscar" value="Solicitar curso" onClick="nuevoCurso(formSolicitarCurso);">
 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href="solicitarCursoPrograma.jsp">Otro programa</a<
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
