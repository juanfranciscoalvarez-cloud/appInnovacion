package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;

public final class nuevoCursoPrograma_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList<String>(2);
    _jspx_dependants.add("/JSP/googlea.jsp");
    _jspx_dependants.add("/JSP/menu.jsp");
  }

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\r\n");
      out.write("\r\n");
      out.write(" \r\n");
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />\r\n");
 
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

      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("<head>\r\n");
      out.write("<title>Solicitar Curso - FESAD</title>\r\n");
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">\r\n");
      out.write("<script language=\"JavaScript\"> \r\n");
      out.write("function mostrarCursos(formulario){\r\n");
      out.write("    if(formulario.programa.options[formulario.programa.selectedIndex].value)\r\n");
      out.write("    {\r\n");
      out.write("        document.location.href=\"solicitarCursoPrograma.jsp?prog=\"+formulario.programa.options[formulario.programa.selectedIndex].value;\r\n");
      out.write("    }\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("   function guardaDatos(formulario)  \r\n");
      out.write("    {  \r\n");
      out.write("       a = \"\";\r\n");
      out.write("       num=0;\r\n");
      out.write(" \r\n");
      out.write("             //alert (\"checks=\"+formulario.agrupos.length);\r\n");
      out.write("       if (formulario.agrupos.length>0)\r\n");
      out.write("       {\r\n");
      out.write("           //alert (\"checks=\"+formulario.agrupos.length);\r\n");
      out.write("            for (i = 0; i < formulario.agrupos.length; i++) \r\n");
      out.write("              { \r\n");
      out.write("                 if(formulario.agrupos[i].checked == true)\r\n");
      out.write("                 {\r\n");
      out.write("                     a+= formulario.agrupos[i].value+\" \";\r\n");
      out.write("                     num++;\r\n");
      out.write("                 } \r\n");
      out.write("              } \r\n");
      out.write("       }\r\n");
      out.write("       else\r\n");
      out.write("       {   //hay solo un check\r\n");
      out.write("           if ( formulario.agrupos.checked==true)\r\n");
      out.write("                a=formulario.agrupos.value;\r\n");
      out.write("       }   \r\n");
      out.write("    // alert (\"marcados=\"+num + \" text:\" + a);\r\n");
      out.write("       document.forms.formNuevoCursoPrograma.dgrupos.value = a;\r\n");
      out.write("   }\r\n");
      out.write(" function marcar( valor)  \r\n");
      out.write("    {  \r\n");
      out.write("        //se verifica si hay varios check\r\n");
      out.write("        if (document.forms[0].agrupos.length>0)\r\n");
      out.write("       {\r\n");
      out.write("        for (i = 0; i < document.forms[0].agrupos.length; i++) \r\n");
      out.write("          { \r\n");
      out.write("             document.forms[0].agrupos[i].checked = valor;\r\n");
      out.write("          } \r\n");
      out.write("       }\r\n");
      out.write("       else\r\n");
      out.write("       { //hay solo uno\r\n");
      out.write("           document.forms[0].agrupos.checked=valor; \r\n");
      out.write("       }    \r\n");
      out.write("   }\r\n");
      out.write("function capturar()\r\n");
      out.write("{\r\n");
      out.write("    //alert(\"grupos=\" +document.forms.formNuevoCursoPrograma.dgrupos.value +\"-\" );\r\n");
      out.write("    if (document.forms.formNuevoCursoPrograma.dgrupos.value==\"\")\r\n");
      out.write("     {\r\n");
      out.write("         alert (\"Debe seleccionar al menos un grupo, para el curso.\\nMarque los grupos que incluirá el curso en el Aula Virtual.\");\r\n");
      out.write("     } \r\n");
      out.write("     else\r\n");
      out.write("     {\r\n");
      out.write("         //nuevaRuta =\r\n");
      out.write("        document.location.href=\"confirmarCursoPrograma.jsp?grupos=\"+\r\n");
      out.write("            document.formNuevoCursoPrograma.dgrupos.value+\r\n");
      out.write("            \"&prog=\"+document.formNuevoCursoPrograma.prog.value+\r\n");
      out.write("            \"&curso=\"+document.formNuevoCursoPrograma.curso.value+\r\n");
      out.write("            \"&coord=\"+document.formNuevoCursoPrograma.coordinador.value+\r\n");
      out.write("            \"&rest=\"+document.formNuevoCursoPrograma.restaurar.value+\r\n");
      out.write("            \"&obs=\"+document.formNuevoCursoPrograma.observaciones.value+\r\n");
      out.write("            \"&tlg=\"+document.formNuevoCursoPrograma.tlg.value;\r\n");
      out.write("     }\r\n");
      out.write("}\r\n");
      out.write("</script>\r\n");
      out.write("<script language=\"JavaScript\" src=\"../JSCRIPT/datetimepicker.js\"></script>\r\n");
      out.write("<link href=\"../estilos_siss.css\" rel=\"stylesheet\" type=\"text/css\">\r\n");
      out.write(" ");
      out.write("\n");
      out.write("\n");
      out.write("<script type=\"text/javascript\">\n");
      out.write("\n");
      out.write("  var _gaq = _gaq || [];\n");
      out.write("\n");
      out.write("  _gaq.push(['_setAccount', 'UA-25286162-1']);\n");
      out.write("\n");
      out.write("  _gaq.push(['_setDomainName', 'uptc.edu.co']);\n");
      out.write("\n");
      out.write("  _gaq.push(['_trackPageview']);\n");
      out.write("\n");
      out.write(" \n");
      out.write("  (function() {\n");
      out.write("\n");
      out.write("    var ga = document.createElement('script'); ga.type = 'text/javascript'; ga.async = true;\n");
      out.write("\n");
      out.write("    ga.src = ('https:' == document.location.protocol ? 'https://ssl' : 'http://www') + '.google-analytics.com/ga.js';\n");
      out.write("\n");
      out.write("    var s = document.getElementsByTagName('script')[0]; s.parentNode.insertBefore(ga, s);\n");
      out.write("\n");
      out.write("  })();\n");
      out.write("\n");
      out.write("</script>");
      out.write(" \r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write(" <div align=\"center\">\r\n");
      out.write("   ");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("<br>  \r\n");
      out.write("\r\n");
      out.write("        ");
      out.write('\r');
      out.write('\n');
 
    Object obj =request.getSession().getAttribute("usuarioActual");
    Usuario us=null;
    Fachada miFachada = new Fachada();
   if (obj!=null)
    {    
        us= (Usuario) obj;
        out.println("Usuario: <b>" + us.getNombrePersona() + "</b>");
        out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"solicitarCursoPrograma.jsp\">Crear Solicitud</a>");
     
        if (us.getRolUsuario().equals("Administrado"))
        {
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verSolicitudesPrograma.jsp?prog=todas&estado=S\">Por Atender</a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verSolicitudesPrograma.jsp?prog=todas&estado=P\">Pendientes</a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verSolicitudesPrograma.jsp?prog=todas\">Todas</a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verResumenSolicitudes.jsp\">Resumen</a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"realizarMigracion.jsp\">Realizar Migración</a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verInfoProfesor.jsp\">Ver Profesor</a>");
            
        }  
        else         
       {     
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verSolicitudesPrograma.jsp\">Consultar Solicitudes</a>");
             out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verSolicitudesPrograma.jsp?prog=todas&estado=P\">Pendientes</a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verResumenSolicitudes.jsp\">Resumen</a>");
        }       
        out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"verInfoEstudiante.jsp\">Consultar Estudiante</a>");
        out.println("&nbsp;&nbsp;&nbsp;&nbsp;<a href=\"iniciarSesion.jsp\">Salir</a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
        Parametro par_= miFachada.getParametros();
        out.println("Actualización SIRA: " + par_.getFechaActualizacionMoodleEs()+"<br><br>");
    }
    
    else
    {  
        out.println("La sesión expiró.  Autentíquese nuevamente.");
        response.sendRedirect("iniciarSesion.jsp");
            
               
      
      out.write("\r\n");
      out.write("        <a href=\"iniciarSesion.jsp\">Iniciar sesión</a>\r\n");
      out.write("        ");

    }
    
      out.write("\r\n");
      out.write("   ");
      out.write(" \r\n");
      out.write("   <br>\r\n");
      out.write("   <span class=\"menInformativo\"><strong>SOLICITUD DE CURSO - FESAD</strong></span><br>\r\n");
      out.write("   <br>\r\n");
      out.write(" </div>\r\n");
      out.write("   <form name=\"formNuevoCursoPrograma\" method=\"post\" action=\"\">\r\n");
      out.write("    <input  name=\"dgrupos\"  id=\"dgrupos\" type=\"hidden\"  value=\"\">\r\n");
      out.write("    <input  name=\"prog\"  id=\"prog\" type=\"hidden\"  value=\"");
      out.print(prog);
      out.write("\">\r\n");
      out.write("    <input  name=\"curso\"  id=\"curso\" type=\"hidden\"  value=\"");
      out.print(curso);
      out.write("\">\r\n");
      out.write("<table width=\"70%\" border=\"0\" align=\"center\" >\r\n");
      out.write("     ");

  if ( prog.equals("") || curso.equals(""))
  {
      response.encodeURL("solicitarCursoPrograma.jsp");
   }
     
      out.write("\r\n");
      out.write(" \r\n");
      out.write("     <tr><td align=\"right\">Programa Académico:</td>\r\n");
      out.write("         <td>");
      out.print(prog);
      out.write("</td>\r\n");
      out.write("     </tr>\r\n");
      out.write("     <tr><td align=\"right\">Asignatura:</td>\r\n");
      out.write("         <td>");
      out.print(curso);
      out.write("&nbsp;&nbsp;-&nbsp;&nbsp;");
      out.print(fachada.getNombreAsignatura(prog,curso));
      out.write("</td>\r\n");
      out.write("     </tr>\r\n");
      out.write("     <tr><td align=\"right\"><b>Proceso Solicitado</b>:</td>\r\n");
      out.write("         <td><select name=\"restaurar\" id=\"restaurar\"  >\r\n");
      out.write("                 <option value=\"NO\">Crear curso nuevo en blanco</option>\r\n");
      out.write("                 <option value=\"19\">Restaurar curso del semestre anterior</option>\r\n");
      out.write("                 <option value=\"AG\">Agregar grupos solicitados a curso solicitado anteriormente</option>\r\n");
      out.write("             </select>\r\n");
      out.write("         </td>\r\n");
      out.write("     </tr>\r\n");
      out.write("     <tr><td align=\"right\">Coordinador:</td>\r\n");
      out.write("         ");

            Profesor prof;
            ArrayList <Profesor> profs = fachada.getProfesoresDeAsignatura(prog, curso);  
            out.print("<td><select name=\"coordinador\"  >");
            for (int j=0;j<profs.size();j++)
           {
                prof=profs.get(j);
                out.println("<option value=\""+ prof.getNroIdenProf()+"\">" +
                        prof.getNombreProfesor()+"</option>");
           }
   
      out.write("\r\n");
      out.write("             </select>\r\n");
      out.write("         </td>\r\n");
      out.write("     </tr>  \r\n");
      out.write("        <tr><td align=\"right\">Matricular todos los grupos a este curso:</td>\r\n");
      out.write("            <td><select name=\"tlg\"  >\"   \r\n");
      out.write("                 <option value=\"S\">Sí, todos los que tengan estudiantes</option> \r\n");
      out.write("                 <option value=\"N\">Sólo especificados en solicitud</option>  \r\n");
      out.write("             </select>\r\n");
      out.write("         </td>\r\n");
      out.write("     </tr>  <tr><td colspan=\"2\" align=\"center\">\r\n");
      out.write("     </tr>\r\n");
      out.write("</table>\r\n");
      out.write("\t<BR>\r\n");
      out.write("        \r\n");
      out.write(" ");
   
//
    ArrayList grupos =fachada.getDetalleGrupos(prog, curso);
  Asignatura asig_;
   

      out.write("\r\n");
      out.write("\r\n");
      out.write("  \r\n");
      out.write("  <table width=\"85%\" border=\"1\" align=\"center\" >\r\n");
      out.write("      <tr>\r\n");
      out.write("          <td class='htitulo' align=\"center\">Sel.</td>\r\n");
      out.write("          <td class='htitulo' align=\"center\">GRUPO</td>\r\n");
      out.write("          <td class='htitulo' align=\"center\">CC.</td>\r\n");
      out.write("          <td class='htitulo' align=\"center\">PROFESOR</td>\r\n");
      out.write("          <td class='htitulo' align=\"center\">SEDE</td>\r\n");
      out.write("          <td class='htitulo' align=\"center\">Estudiantes</td>\r\n");
      out.write("          <td class='htitulo' align=\"center\">Solicitado</td>\r\n");
      out.write("      </tr>\r\n");
      out.write("      ");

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
    
      out.write("\r\n");
      out.write("    <tr>\r\n");
      out.write("        <td></td>\r\n");
      out.write("        <td colspan=\"5\">\r\n");
      out.write("  &nbsp;&nbsp;<a href=\"#\" onClick=\"marcar(true);\">Marcar Todos</a>\r\n");
      out.write("&nbsp;&nbsp;<a href=\"#\" onClick=\"marcar(false);\">Desmarcar Todos</a>\r\n");
      out.write(" &nbsp;&nbsp;&nbsp;&nbsp;<b>Total cursos: ");
      out.print(i);
      out.write("</b>       </td>\r\n");
      out.write("    <tr>\r\n");
      out.write("</table>\r\n");
      out.write("    <br>\r\n");
      out.write("<table width=\"80%\" border=\"0\" align=\"center\" >\r\n");
      out.write("    <tr>\r\n");
      out.write("        <td>Observación: </td>\r\n");
      out.write("        <td> <textarea name=\"observaciones\" cols=\"55\" rows=\"4\"></textarea></td>    \r\n");
      out.write("    </tr>\r\n");
      out.write("    <tr>\r\n");
      out.write("        <td colspan=\"2\" align=\"center\">\r\n");
      out.write("          <input type=\"button\" name=\"bbuscar\" value=\"Enviar Solicitud\" onClick=\"guardaDatos(formNuevoCursoPrograma);capturar();\">\r\n");
      out.write("          &nbsp;&nbsp;&nbsp;<a href=\"solicitarCursoPrograma.jsp?prog=");
      out.print(prog);
      out.write("\">Cancelar</a>&nbsp;&nbsp;&nbsp\r\n");
      out.write("        </td>\r\n");
      out.write("    </tr> \r\n");
      out.write("        \r\n");
      out.write("</table>\r\n");
      out.write("  </form>\r\n");
      out.write("\r\n");
      out.write("</body>\r\n");
      out.write("</html>\r\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
