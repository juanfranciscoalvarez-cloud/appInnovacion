<%@page contentType="text/html"%>
<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<% 
    Fachada fachada=null;
    fachada=new Fachada();
    int i=0;
    
  HttpSession sesion= request.getSession();
  Vector programas;
 String parametro=request.getParameter("prog");
 String prog="";

 if(parametro!=null)
     prog=parametro;
 parametro=request.getParameter("curso");
 String curso="";
 if(parametro!=null)
     curso=parametro;
%>
<html>
<head>
<title>Solicitar Curso - FESAD</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="JavaScript"> 
function mostrarCursos(formulario){
    if(formulario.programa.options[formulario.programa.selectedIndex].value)
    {
        document.location.href="solicitarCursoPrograma.jsp?prog="+formulario.programa.options[formulario.programa.selectedIndex].value;
    }
}

   function guardaDatos(formulario)  
    {  
       a = "";
       num=0;
 
             //alert ("checks="+formulario.agrupos.length);
       if (formulario.agrupos.length>0)
       {
           //alert ("checks="+formulario.agrupos.length);
            for (i = 0; i < formulario.agrupos.length; i++) 
              { 
                 if(formulario.agrupos[i].checked == true)
                 {
                     a+= formulario.agrupos[i].value+" ";
                     num++;
                 } 
              } 
       }
       else
       {   //hay solo un check
           if ( formulario.agrupos.checked==true)
                a=formulario.agrupos.value;
       }   
    // alert ("marcados="+num + " text:" + a);
       document.forms.formNuevoCursoPrograma.dgrupos.value = a;
   }
 function marcar( valor)  
    {  
        //se verifica si hay varios check
        if (document.forms[0].agrupos.length>0)
       {
        for (i = 0; i < document.forms[0].agrupos.length; i++) 
          { 
             document.forms[0].agrupos[i].checked = valor;
          } 
       }
       else
       { //hay solo uno
           document.forms[0].agrupos.checked=valor; 
       }    
   }
function capturar()
{
    //alert("grupos=" +document.forms.formNuevoCursoPrograma.dgrupos.value +"-" );
    if (document.forms.formNuevoCursoPrograma.dgrupos.value=="")
     {
         alert ("Debe seleccionar al menos un grupo, para el curso.\nMarque los grupos que incluirá el curso en el Aula Virtual.");
     } 
     else
     {
         //nuevaRuta =
        document.location.href="confirmarCursoPrograma.jsp?grupos="+
            document.formNuevoCursoPrograma.dgrupos.value+
            "&prog="+document.formNuevoCursoPrograma.prog.value+
            "&curso="+document.formNuevoCursoPrograma.curso.value+
            "&coord="+document.formNuevoCursoPrograma.coordinador.value+
            "&rest="+document.formNuevoCursoPrograma.restaurar.value+
            "&obs="+document.formNuevoCursoPrograma.observaciones.value+
            "&tlg="+document.formNuevoCursoPrograma.tlg.value;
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
   <form name="formNuevoCursoPrograma" method="post" action="">
    <input  name="dgrupos"  id="dgrupos" type="hidden"  value="">
    <input  name="prog"  id="prog" type="hidden"  value="<%=prog%>">
    <input  name="curso"  id="curso" type="hidden"  value="<%=curso%>">
<table width="70%" border="0" align="center" >
     <%
  if ( prog.equals("") || curso.equals(""))
  {
      response.encodeURL("solicitarCursoPrograma.jsp");
   }
     %>
 
     <tr><td align="right">Programa Académico:</td>
         <td><%=prog%></td>
     </tr>
     <tr><td align="right">Asignatura:</td>
         <td><%=curso%>&nbsp;&nbsp;-&nbsp;&nbsp;<%=fachada.getNombreAsignatura(prog,curso)%></td>
     </tr>
     <tr><td align="right"><b>Proceso Solicitado</b>:</td>
         <td><select name="restaurar" id="restaurar"  >
                 <option value="NO">Crear curso nuevo en blanco</option>
                 <option value="19">Restaurar curso del semestre anterior</option>
                 <option value="AG">Agregar grupos solicitados a curso solicitado anteriormente</option>
             </select>
         </td>
     </tr>
     <tr><td align="right">Coordinador:</td>
         <%
            Profesor prof;
            ArrayList <Profesor> profs = fachada.getProfesoresDeAsignatura(prog, curso);  
            out.print("<td><select name=\"coordinador\"  >");
            for (int j=0;j<profs.size();j++)
           {
                prof=profs.get(j);
                out.println("<option value=\""+ prof.getNroIdenProf()+"\">" +
                        prof.getNombreProfesor()+"</option>");
           }
   %>
             </select>
         </td>
     </tr>  
        <tr><td align="right">Matricular todos los grupos a este curso:</td>
            <td><select name="tlg"  >"   
                 <option value="S">Sí, todos los que tengan estudiantes</option> 
                 <option value="N">Sólo especificados en solicitud</option>  
             </select>
         </td>
     </tr>  <tr><td colspan="2" align="center">
     </tr>
</table>
	<BR>
        
 <%   
//
    ArrayList grupos =fachada.getDetalleGrupos(prog, curso);
  Asignatura asig_;
   
%>

  
  <table width="85%" border="1" align="center" >
      <tr>
          <td class='htitulo' align="center">Sel.</td>
          <td class='htitulo' align="center">GRUPO</td>
          <td class='htitulo' align="center">CC.</td>
          <td class='htitulo' align="center">PROFESOR</td>
          <td class='htitulo' align="center">SEDE</td>
          <td class='htitulo' align="center">Estudiantes</td>
          <td class='htitulo' align="center">Solicitado</td>
      </tr>
      <%
        String num;
        for ( i=0;i<grupos.size();i++)
        {
            asig_= (Asignatura)grupos.get(i);
            out.println("<tr>");
            if (asig_.getNumSolicitud()==null && asig_.getNumEstudiantes()!=null )
            { 
                out.println("<td align='center'><input type=\"checkbox\" name=\"agrupos" +  
                            "\" value=\"" + asig_.getGrupo() + "\"></td>");
            }
            else
            {
                out.println("<td></td>"); 
            }
            out.println(" <td align='right'>" + asig_.getGrupo()+ "</td>");
            out.println(" <td align='right'>" + asig_.getNroIdenProf()+ "</td>");
            out.println(" <td>" + asig_.getNombreProfesor()+ "</td>");
            out.println(" <td>" + asig_.getNombreSede()+ "</td>");
            num="<b>0</b>";
            if (asig_.getNumEstudiantes()!=null)
                num=asig_.getNumEstudiantes();
            out.println(" <td align='center'>" + num+ "</td>");
            num="";
            if (asig_.getNumSolicitud()!=null)
            {    num=asig_.getNumSolicitud();
            
             out.println(" <td align='center'><a href=\"verDetalleSolicitud.jsp?idsol="+
                     num +  "\"><img src=\"../IMAGENES/ok.jpg\"> </a></td>");
                        }else
             out.println(" <td align='center'>No </a></td>");
                            
            out.println("</tr>");
        }
    %>
    <tr>
        <td></td>
        <td colspan="5">
  &nbsp;&nbsp;<a href="#" onClick="marcar(true);">Marcar Todos</a>
&nbsp;&nbsp;<a href="#" onClick="marcar(false);">Desmarcar Todos</a>
 &nbsp;&nbsp;&nbsp;&nbsp;<b>Total cursos: <%=i%></b>       </td>
    <tr>
</table>
    <br>
<table width="80%" border="0" align="center" >
    <tr>
        <td>Observación: </td>
        <td> <textarea name="observaciones" cols="55" rows="4"></textarea></td>    
    </tr>
    <tr>
        <td colspan="2" align="center">
          <input type="button" name="bbuscar" value="Enviar Solicitud" onClick="guardaDatos(formNuevoCursoPrograma);capturar();">
          &nbsp;&nbsp;&nbsp;<a href="solicitarCursoPrograma.jsp?prog=<%=prog%>">Cancelar</a>&nbsp;&nbsp;&nbsp
        </td>
    </tr> 
        
</table>
  </form>

</body>
</html>
