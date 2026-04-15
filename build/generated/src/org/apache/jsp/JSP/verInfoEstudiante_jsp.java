package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;

public final class verInfoEstudiante_jsp extends org.apache.jasper.runtime.HttpJspBase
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

    Vector listaCita = null;
    Fachada fachada = null;
    fachada = new Fachada();
    int i = 0;
    Object objUs = request.getSession().getAttribute("usuarioActual");
    Usuario usuarioS_ = null;
    if (objUs != null) {
        usuarioS_ = (Usuario) objUs;
    }
    if (usuarioS_ == null) //|| !usuarioS_.getRolUsuario().equals("Administrado"))
    {
        out.println("No tiene privilegios para acceder a los datos de un estudiante.");
        return;
    }

    HttpSession sesion = request.getSession();
    Vector programas;
    String codEstudiante = "";
    String emailEstudiante = "";
    String docEstudiante = "";
    int filtro;

    filtro = 0;
    /**
     * Se valida por que párametro va a realizar la busqueda en la base de datos
     * de SIRA
     *
     * @Miguel Cortez @Juan Alvarez
     */
    if (request.getParameter("codigo") != null && !request.getParameter("codigo").isEmpty() ) {
        codEstudiante = request.getParameter("codigo");
        filtro = 1;
    } else if (request.getParameter("email") != null && !request.getParameter("email").isEmpty()) {
        emailEstudiante = request.getParameter("email");
        filtro = 2;
    } else if (request.getParameter("documento") != null && !request.getParameter("documento").isEmpty()) {
        docEstudiante = request.getParameter("documento");
        filtro = 3;
    }



      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("    <head>\r\n");
      out.write("        <title>Ver Información Estudiante</title>\r\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">\r\n");
      out.write("\r\n");
      out.write("        <script language=\"JavaScript\" src=\"../JSCRIPT/datetimepicker.js\"></script>\r\n");
      out.write("        <link href=\"../estilos_siss.css\" rel=\"stylesheet\" type=\"text/css\">\r\n");
      out.write("        ");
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
      out.write("    </head>\r\n");
      out.write("    <body>\r\n");
      out.write("        <div align=\"center\">\r\n");
      out.write("            ");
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
      out.write("            <br>\r\n");
      out.write("            <span class=\"menInformativo\"><strong>CONSULTA DE INFORMACION ESTUDIANTE UPTC - SIRA</strong></span><br>\r\n");
      out.write("            <br>\r\n");
      out.write("            Fecha Consulta: ");
      out.print(fachada.getFechaHoraActual());
      out.write("\r\n");
      out.write("        </div>\r\n");
      out.write("        ");

            if (!request.getMethod().equals("POST")) {
        
      out.write("\r\n");
      out.write("        <BR> \r\n");
      out.write("        <form action=\"verInfoEstudiante.jsp\" method=\"post\" name=\"form_buscar_estudiante\">\r\n");
      out.write("            <table width=\"460\" align=\"center\" border=\"0\" >\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"252\" align=\"right\">CODIGO ESTUDIANTE:</td>\r\n");
      out.write("                    <td width=\"192\"><label for=\"codigo\"></label>\r\n");
      out.write("                        <input type=\"text\" name=\"codigo\" id=\"codigo\" /></td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                \r\n");
      out.write("                <!--Alfredo se agrega caja para pedir correo-->\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td align=\"right\">CORREO:</td>\r\n");
      out.write("                    <td><input type=\"text\" name=\"email\" id=\"email\"/>@uptc.edu.co</td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <!--Se agrega campo para buscar por número de documento-->\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td align=\"right\">NÚMERO DE DOCUMENTO:</td>\r\n");
      out.write("                    <td><input type=\"text\" name=\"documento\" id=\"documento\" /></td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <!-- Alfredo finaliza cambios-->\r\n");
      out.write("            </table>\r\n");
      out.write("            <p>\r\n");
      out.write("            <center><input type=\"submit\" name=\"Enviar\" id=\"Buscar\" value=\"Buscar\" /></center>\r\n");
      out.write("        </p>\r\n");
      out.write("    </form>\r\n");
      out.write("    <table width=\"70%\" border=\"0\" align=\"center\" >\r\n");
      out.write("        ");

        } else //si es post, debe revisarse los parámetros
        {
        
      out.write("\r\n");
      out.write("\r\n");
      out.write("        ");

            String tempN_ = "";
            //ya hay solicitudes 

            if (codEstudiante.equals("") && emailEstudiante.equals("") && docEstudiante.equals("")) {
                out.println("Debe indicar un código, correo o número de documento para poder consultar los datos");
                return;
            }

            ArrayList<EstudianteSIRA> listaE = new ArrayList();

            switch (filtro) {
                case 1:
                    listaE = fachada.getAsignaturasEstudianteSIRA(codEstudiante, 1);
                    break;
                case 2:
                    listaE = fachada.getAsignaturasEstudianteSIRA(emailEstudiante, 2);
                    break;
                case 3:
                    listaE = fachada.getAsignaturasEstudianteSIRA(docEstudiante, 3);
                    break;
                default:
                    break;
            }

            EstudianteSIRA estudiante;
            int m = 0;
            out.println("<BR><table WIDTH=\"50%\" align=\"center\"> ");
            for (m = 0; m < listaE.size(); m++) {
                estudiante = listaE.get(m);
                if (m == 0) {
                    out.println("<tr><td align=\"center\" COLSPAN=\"4\"> <B>DATOS BASICOS ESTUDIANTE</b></td></tr>");
                    out.println("<tr>");
                    out.println("<td>" + estudiante.getCodigoEstudiante() + "</td>");
                    out.println("<td>" + estudiante.getNombreEstudiante() + "</td>");
                    out.println("<td>" + estudiante.getApellidoEstudiante() + "</td>");
                    out.println("<td>" + estudiante.getEmail() + "</td>");
                    if (usuarioS_.getRolUsuario().equals("Administrado")) {
                        out.println("<td>" + estudiante.getDocumentoEstudiante() + "</td>");
                    }
                    out.println("</tr><tr>");
                    out.println("<td align=\"center\" colspan=\"4\"><br>" + estudiante.getProgramaAcademico() + " - " + estudiante.getNombreFacultad() + "</td>");

                    out.println("</table><br><table  border=\"1\" align=\"center\">");
                    out.println("<tr><td align=\"center\" COLSPAN=\"6\"> <B>INFORMACION ASIGNATURAS</b><BR></td></tr>");

                    out.println("<tr>");
                    out.println("<td>CODIGO AS.</td>");
                    out.println("<td>CODIGO ASIGNATURA</td>");
                    out.println("<td>GRUPO</td>");
                    out.println("<td>SEDE</td>");
                    out.println("<td>PERIODO</td>");
                    out.println("<td>ESTADO</td>"); //Agrega Alfredo
                    out.println("</tr>");
                }
                out.println("<tr>");
                out.println("<td>" + estudiante.getCodigoAsignatura() + "</td>");
                out.println("<td>" + estudiante.getNombreAsignatura() + "</td>");
                out.println("<td>" + estudiante.getGrupo() + "</td>");
                out.println("<td>" + estudiante.getNombreSede() + "</td>");
                out.println("<td>" + estudiante.getNumeroPeriodo() + "</td>");
                out.println("<td>" + estudiante.getEstado() + "</td>"); //Agrega Alfredo
                out.println("</tr>");
            }
        
      out.write("\r\n");
      out.write("        <tr><td colspan=\"6\"> <br>Total asignaturas :  ");
      out.print(m);
      out.write("</td></tr>\r\n");
      out.write("    </table>\r\n");
      out.write("    ");

        if (m == 0) {
            out.println("<BR><BR><b>El estudiante no tiene información, puede deberse a diversas causas como:</b><br>");
            out.println("  - Estudiante no matriculado<br>");
            out.println("  - Código o número de documento incorrecto o no existente<br>");
            out.println("  - Estudiante sin asignaturas inscritas<br>");
            out.println("  - Estudiante con terminación académica<br>");
        }
        /*
   * <input type="button" name="bbuscar" value="Ver Solicitudes" onClick="nuevoCurso(formSolicitarCurso);">
         */
    
      out.write("\r\n");
      out.write("\r\n");
      out.write("    ");

        }//cierra el else si es post
    
      out.write("\r\n");
      out.write("\r\n");
      out.write("    <BR>\t<BR>\r\n");
      out.write("    <BR>\r\n");
      out.write("\r\n");
      out.write("<center> <a href=\"verInfoEstudiante.jsp\">Otro estudiante</a></center>\t<BR>\r\n");
      out.write("\r\n");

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
