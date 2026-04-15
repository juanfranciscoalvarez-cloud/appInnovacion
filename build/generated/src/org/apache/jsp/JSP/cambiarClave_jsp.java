package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;

public final class cambiarClave_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<link href=\"../estilos_siss.css\" rel=\"stylesheet\" type=\"text/css\">\n");
      out.write("<html>\n");
      out.write("<head><title>Cambio de Clave de Usuario</title>\n");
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
      out.write(" </head>\n");
      out.write("<body>\n");
      out.write("\n");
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
      out.write(" \n");
      out.write("\n");
      out.write("<div align=\"center\" class='htitulo'>CAMBIO DE CLAVE DE USUARIO</div><BR>\n");

    if ( request.getAttribute("Message")!=null    )
    {

      out.write("      <font color=\"#CC3300\"><b>");
      out.print( request.getAttribute("Message"));
      out.write("</b></font>\n");
 }
      out.write("\n");
      out.write("<div align=center>\n");
      out.write("<form name=\"changePassword\" action=\"controlador\" method=POST>\n");
      out.write("<table width=\"67%\" border=\"0\">\n");
      out.write("<tr>\n");
      out.write(" <td width=\"46%\"><div align=\"right\"><b>CLAVE ANTERIOR:</b></td>\n");
      out.write("<td width=\"54%\">\n");
      out.write("<input type=\"password\" size=20 value=\"\" name=\"antiguo_password\">  </td> </tr>\n");
      out.write("<tr>\n");
      out.write(" <td width=\"46%\"><div align=\"right\"><b>NUEVA CLAVE:</b></td>\n");
      out.write("<td width=\"54%\">\n");
      out.write("<input type=\"password\" size=20 value=\"\" name=\"nuevo_password\">  </td> </tr>\n");
      out.write("<tr>\n");
      out.write(" <td width=\"46%\"><div align=\"right\"><b>CONFIRMACION NUEVA CLAVE:</b></td>\n");
      out.write("<td width=\"54%\">\n");
      out.write("<input type=\"password\" size=20 value=\"\" name=\"nuevo_password2\">  </td> </tr>\n");
      out.write("\n");
      out.write("<tr>  <td width=\"54%\">&nbsp;</td> \n");
      out.write("<td><input type=\"button\" name=\"Submit\" value=\"Cambiar Clave\" onClick=\"procesarFormulario()\"></td>\n");
      out.write("</tr></table>\n");
      out.write("<input type=\"hidden\" value=\"cambiar_clave\" name=\"operation\">\n");
      out.write("</form><br><br><br>\n");
      out.write("\n");
      out.write("<script type=\"text/javascript\">\n");
      out.write("    document.changePassword.antiguo_password.focus();\n");
      out.write("</script>\n");
      out.write("<script language=\"JavaScript\">\n");
      out.write("function procesarFormulario(){ \n");
      out.write("    message_ = \"\";\n");
      out.write("    element_ = document.changePassword.antiguo_password;\n");
      out.write("    if(  element_.value==\"\" ) \n");
      out.write("        message_ = message_ + \" -Contraseña anterior\\n\";\n");
      out.write("    element_ = document.changePassword.nuevo_password;\n");
      out.write("    if(  element_.value==\"\" ) \n");
      out.write("        message_ = message_ + \" -Contraseña nueva.\\n\";\n");
      out.write("    element_ = document.changePassword.nuevo_password2;\n");
      out.write("    if(  element_.value==\"\" ) \n");
      out.write("        message_ = message_ + \" -Confirmación contraseña nueva \\n\";\n");
      out.write("    if ( document.changePassword.antiguo_password.value == document.changePassword.nuevo_password.value )\n");
      out.write("    {\n");
      out.write("        message_ = \"La contraseña anterior y la nueva no pueden ser iguales!, por favor cambie la nueva clave.\" ;\n");
      out.write("        document.changePassword.nuevo_password.focus();\n");
      out.write("    }\n");
      out.write("    if ( document.changePassword.nuevo_password2.value != document.changePassword.nuevo_password.value )\n");
      out.write("    {\n");
      out.write("        message_ = \"La contraseña nueva y la confirmación no conciden!, por favor digítelas nuevamente.\" ;\n");
      out.write("        document.changePassword.nuevo_password.focus();\n");
      out.write("    }\n");
      out.write("    if ( message_ == \"\")\n");
      out.write("    {\n");
      out.write("        document.changePassword.submit();\n");
      out.write("    }\n");
      out.write("    else\n");
      out.write("    {\n");
      out.write("        alert( \"Por favor, ingresar el(los) siguiente(s) dato(s):\\n\" + message_ );\n");
      out.write("        i_=0;\n");
      out.write("        while ( document.changePassword[i_++].value!=\"\" && i_<3){};\n");
      out.write("        document.changePassword[i_-1].focus();\n");
      out.write("     //   document.changePassword[i_-1].select();\n");
      out.write("    }\n");
      out.write("}\n");
      out.write("</script>\n");
      out.write("</body>\n");
      out.write("</html>");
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
