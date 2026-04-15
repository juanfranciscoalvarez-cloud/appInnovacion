<%@page contentType="text/html"%>
<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<% 
    Fachada fachada=null;
    fachada=new Fachada();
    int i=0;

     HttpSession sesion= request.getSession();

 String parametro=request.getParameter("prog");
 String prog="";
 String curso="";
 String restaurar="";
 String dgrupos="";
 String coordinador="";
  String obs="";
  String guardar="";
  String tlg="N";
 if(parametro!=null)
     prog=parametro;
 parametro=request.getParameter("curso");
 if(parametro!=null)
     curso=parametro;
 parametro=request.getParameter("rest");
 if(parametro!=null)
     restaurar=parametro;
 parametro=request.getParameter("grupos");
 if(parametro!=null)
     dgrupos=parametro;
 parametro=request.getParameter("coord");
 if(parametro!=null)
     coordinador=parametro;
 parametro=request.getParameter("obs");
 if(parametro!=null)
     obs=parametro;
 parametro=request.getParameter("guardar");
 if(parametro!=null)
     guardar=parametro;
  parametro=request.getParameter("tlg");
 if(parametro!=null)
     tlg=parametro;
 Profesor prof = fachada.getProfesor(coordinador);
 request.setAttribute("accion", "nuevoCursoPrograma");
 if (  guardar.equals("S") )
 {    
     request.setAttribute("accion", "nuevoCursoPrograma");
   RequestDispatcher rD_= request.getRequestDispatcher("../Controlador");
   rD_.forward( request, response);
  }
 
 %>
<html>
<head>
<title>Confirmar solicitud Curso - FESAD</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="JavaScript"> 
function enviar(formulario){
        document.location.href="guardaCursoPrograma.jsp?prog="+formulario.prog.value +
            "&grupos=" + formulario.grupos.value + 
            "&obs=" + formulario.obs.value + 
            "&coord=" + formulario.coord.value + 
            "&rest=" + formulario.restaurar.value +
            "&curso=" + formulario.curso.value +
            "&guardar=S" + 
            "&tlg=" + formulario.tlg.value; 
    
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
   <span class="menInformativo"><strong>CONFIRMAR SOLICITUD DE CURSO - FESAD</strong></span><br>
   <br>
 </div>
  <form name="formSolicitarCurso" method="post" action="confirmarCursoPrograma.jsp">
<table width="70%" border="0" align="center" >
  <tr>
    <td width="20%" align="right" >Programa Académico: </td>
   <td>
       <%=prog%>
   </td>
  </tr>
  <tr><td align="right">Asignatura:</td>
      <td> <%=curso%> - <%=fachada.getNombreAsignatura(prog,curso)%>        </td></tr>
<tr><td align="right">Coordinador:</td>
    <td> <%=prof.getNombreProfesor()%> </td></tr>
<tr><td align="right">Proceso Solicitado:</td>
    <td style="font-weight:  bold"> <%
              if (restaurar.equals("NO"))
                                {
                                       out.print("Crear curso nuevo - EN BLANCO");
                                }
                                    else if(restaurar.equals("AG"))
                                {
                                       out.print("Agregar grupos indicados al Curso Existente en el programa");
                                }
                                else if(restaurar.equals("19"))
                                {
                                       out.print("Restaurar Contenidos del semestre anterior - Moodle 1.9 - Formato antigüo");
                                } else if(restaurar.equals("OV"))
                                {
                                       out.print("Restaurar OVA Unicaldas");
                                }
                                else 
                                {
                                    out.print("Restaurar Contenido Nuevo EDUVIRTUAL - Pestañas");

                                }
                                  
            
            %>        </td></tr>
<tr><td align="right">Matricular todos los grupos a este curso:</td>
    <td style="font-weight:  bold"> <%
              if (tlg.equals("N"))
                                {
                                       out.print("No, sólo los especificados.");   
                                }
                                else 
                                {
                                      out.print("Sí, todos los que tengan estudiantes");
                          

                                }
                                  
            
            %>        </td></tr>
<tr><td align="right">Observaciones:</td>
    <td > <%=obs%>        </td></tr>

  <input type="hidden" name="prog" value="<%=prog%>">
  <input type="hidden" name="curso" value="<%=curso%>">
  <input type="hidden" name="restaurar" value="<%=restaurar%>">
  <input type="hidden" name="coord" value="<%=coordinador%>">
  <input type="hidden" name="grupos" value="<%=dgrupos%>">
  <input type="hidden" name="obs" value="<%=obs%>">
  <input type="hidden" name="atencion" value="crear">
  <input type="hidden" name="tlg" value="<%=tlg%>">
 </td></tr> 
</table>
  <br>
  <table width="75%" border="0" align="center" >
      <tr><td align="center" colspan="6" class="htitulo">Grupos</td></tr>
 <tr>
     <td align="center" style="font-weight: bold">GRUPO</td>
     <td align="center" style="font-weight: bold">SEDE</td>
     <td align="center" style="font-weight: bold">DOCENTE</td>
     <td align="center" style="font-weight: bold">CEDULA</td>
     <td align="center" style="font-weight: bold">EMAIL</td>
     <td align="center" style="font-weight: bold">ESTUDIANTES</td>
     <%
  if ( prog.equals("") || curso.equals("") )
  {
        out.println("La información no se envió correctamente");
   }     
 else
   {
         Vector v= new Vector();
         Vector v2= new Vector();
            
         StringTokenizer cadena=new StringTokenizer(request.getParameter("grupos"));
         String opcion;
         int i_=0;
         
        // System.out.println("hvalores=" + request.getParameter("hvalores"));
         // la cadena son los codigos de los procedimientos
        
         while(cadena.hasMoreTokens())
         {   
            v.add(cadena.nextToken());
         }
         Asignatura asig=null;
         String temp;
         Object dt;
           //se muestra la información por curso
           for (i=0; i<v.size();i++)
           {
          //     System.out.println("i=?" + i + " size " + v.size());
               dt= v.get(i);
               temp=dt.toString();
          /*      if (temp==null)
                      System.out.println("es nulo");  
              else
              {
           */
//                out.println("-"+temp+"-"+temp.trim()+"-");
             asig=fachada.getInfoAsignaturaConNumEstudiantes(prog, curso, temp.trim());
             out.println("<tr>");
               out.println("<td align=\"right\">" + asig.getGrupo() +  "</td>");
               out.println("<td align=\"left\">" + asig.getNombreSede() +  "</td>");
               out.println("<td align=\"left\">" + asig.getNombreProfesor() +  "</td>");
               out.println("<td align=\"right\">" + asig.getNroIdenProf() +  "</td>");
               out.println("<td align=\"left\">" + asig.geteMail() +  "</td>");
               temp="<b>0</b>";
               if (asig.getNumEstudiantes()!=null)
                   temp=asig.getNumEstudiantes();
               out.println("<td align=\"center\">" + temp +  "</td>");
             out.println("</tr>");        
             
       //      }
           //  out.println("asig" + asig.getNumEstudiantes());
           }
           out.println("<tr><td colspan=\"5\" align=\"center\"><b>Total Grupos Incluidos en Solicitud: "+ i + "</b></td></tr>");
    %>
     <tr><td colspan="5" align="center">
 <input type="button" name="bbuscar" value="Guardar Solicitud" onClick="enviar(formSolicitarCurso);">
 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href="#">Regresar</a>
 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href="solicitarCursoPrograma.jsp?prog=<%=prog%>">Cancelar</a>
 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href="solicitarCursoPrograma.jsp">Otro programa</a>
     </tr>
     <%
    //     }
     %>
</table>
	<BR>
 <%   
	}
%>
</form>
</body>
</html>
