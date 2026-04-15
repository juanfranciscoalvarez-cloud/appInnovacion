package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;

public final class solicitarCursoPrograma_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("<head>\r\n");
      out.write("<title>Solicitar Curso - Facultad de Estudios a Distancia - FESAD</title>\r\n");
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">\r\n");
      out.write("<script language=\"JavaScript\"> \r\n");
      out.write("function mostrarCursos(formulario){\r\n");
      out.write("    if(formulario.programa.options[formulario.programa.selectedIndex].value)\r\n");
      out.write("    {\r\n");
      out.write("        document.location.href=\"solicitarCursoPrograma.jsp?prog=\"+formulario.programa.options[formulario.programa.selectedIndex].value;\r\n");
      out.write("    }\r\n");
      out.write("}\r\n");
      out.write("function nuevoCurso(formulario){\r\n");
      out.write("    if(formulario.programa.value && \r\n");
      out.write("    formulario.curso.options[formulario.curso.selectedIndex].value )\r\n");
      out.write("    {\r\n");
      out.write("        document.location.href=\"nuevoCursoPrograma.jsp?prog=\"+formulario.programa.value+\r\n");
      out.write("                \"&curso=\"+formulario.curso.options[formulario.curso.selectedIndex].value;\r\n");
      out.write("    }\r\n");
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
      out.write("\r\n");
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
      out.write("  <form name=\"formSolicitarCurso\" method=\"post\" action=\"\">\r\n");
      out.write("<table width=\"70%\" border=\"0\" align=\"center\" >\r\n");
      out.write("     ");

  if ( prog.equals(""))
  {
        programas = fachada.getNombresProgramas();
    
      out.write("\r\n");
      out.write(" \r\n");
      out.write("  <tr>\r\n");
      out.write("    <td width=\"12%\" >Programa Académico: </td>\r\n");
      out.write("   <td>\r\n");
      out.write(" <select name=\"programa\">\r\n");
      out.write("     <option value=\"\">[  Seleccione programa  ]</option>\r\n");
      out.write("   ");

    for (int i_=0; i_<programas.size();i_++)
    {
        out.print("<option value=\"" + programas.get(i_) );
        if ( programas.get(i_).toString().equals(prog))
            out.print(" selected ");
        out.print( "\">"+programas.get(i_) );
        out.println("</option >");
    }    
     
      out.write("\r\n");
      out.write("  </select>   \r\n");
      out.write("   </td>\r\n");
      out.write("  </tr>\r\n");
      out.write("  <tr><td align=\"center\" colspan=\"2\">\r\n");
      out.write(" <input type=\"button\" name=\"bbuscar\" value=\"Ver asignaturas\" onClick=\"mostrarCursos(formSolicitarCurso);\">\r\n");
      out.write("         </td></tr>\r\n");

  }
  else
  {
     Vector cursos  = fachada.getAsignaturasConEstudiantes(prog);
               
     
      out.write("\r\n");
      out.write("  <input type=\"hidden\" name=\"programa\" value=\"");
      out.print(prog);
      out.write("\">\r\n");
      out.write("     <tr><td>Programa Académico:</td>\r\n");
      out.write("         <td>");
      out.print(prog);
      out.write("</td>\r\n");
      out.write("     </tr>\r\n");
      out.write("     <tr><td>Asignatura</td>\r\n");
      out.write("         <td>    \r\n");
      out.write("   <select name=\"curso\">\r\n");
      out.write("     <option value=\"\">[  Seleccione Asignatura ]</option>\r\n");
      out.write("     ");

      Asignatura asig;
      for (int i_=0; i_<cursos.size();i_++)
      {
        asig = (Asignatura)cursos.get(i_);
      
        out.print("<option value=\"" + asig.getNroAsignatura() );
        out.print( "\">"+ asig.getNombreAsignatura() + " - " +
                    asig.getNroAsignatura() );
        out.println("</option >");
      }
     
      out.write("\r\n");
      out.write("   </select> \r\n");
      out.write(" </td></tr>\r\n");
      out.write("     <tr><td colspan=\"2\" align=\"center\">\r\n");
      out.write(" <input type=\"button\" name=\"bbuscar\" value=\"Solicitar curso\" onClick=\"nuevoCurso(formSolicitarCurso);\">\r\n");
      out.write(" &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href=\"solicitarCursoPrograma.jsp\">Otro programa</a<\r\n");
      out.write("     </tr>\r\n");
      out.write("     ");

         }
     
      out.write("\r\n");
      out.write("</table>\r\n");
      out.write("\t<BR>\r\n");
      out.write(" ");
   
//	}

      out.write("\r\n");
      out.write("</form>\r\n");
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
