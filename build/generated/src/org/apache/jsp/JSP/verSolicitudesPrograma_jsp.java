package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;

public final class verSolicitudesPrograma_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("<head>\r\n");
      out.write("<title>Solicitar Curso - FESAD</title>\r\n");
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">\r\n");
      out.write("<script language=\"JavaScript\"> \r\n");
      out.write("function mostrarCursos(formulario){\r\n");
      out.write("    if(formulario.programa.options[formulario.programa.selectedIndex].value)\r\n");
      out.write("    {\r\n");
      out.write("        document.location.href=\"verSolicitudesPrograma.jsp?prog=\"+formulario.programa.options[formulario.programa.selectedIndex].value;\r\n");
      out.write("    }\r\n");
      out.write("}\r\n");
      out.write("\r\n");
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
      out.write("   <span class=\"menInformativo\"><strong>SOLICITUDES REALIZADAS</strong></span><br>\r\n");
      out.write("   <br>\r\n");
      out.write(" </div>\r\n");
      out.write("  <form name=\"formSolicitarCurso\" method=\"post\" action=\"\">\r\n");
      out.write("<table width=\"85%\" border=\"1\" align=\"center\" >\r\n");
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
     
      out.write("\r\n");
      out.write("  \r\n");
      out.write("   <input type=\"hidden\" name=\"programa\" value=\"");
      out.print(prog);
      out.write("\">\r\n");
      out.write("   <tr><td colspan=\"1\">Programa Académico:</td>\r\n");
      out.write("       <td colspan=\"14\">");
      out.print(prog);
      out.write("</td>\r\n");
      out.write("     </tr> \r\n");
      out.write("     ");

         }
     
      out.write("\r\n");
      out.write("     <tr><td colspan=\"16\"></td></tr>\r\n");
      out.write("     <tr>\r\n");
      out.write("         <td colspan=\"3\">NUMERO</td>\r\n");
      out.write("         <td>CODIGO ASIG.</td>\r\n");
      out.write("         <td>NOMBRE ASIGNATURA</td>\r\n");

            if (prog.equals(""))
                out.println("<td>PROGRAMA ACADEMICO</td>");

      out.write("         \r\n");
      out.write("         <td >GRUPOS</td>\r\n");
      out.write("         <td>SOLICITUD</td>\r\n");
      out.write("          <td>TODOS LOS GRUPOS</td>\r\n");
      out.write("         <td>ESTADO SOLICITUD</td>\r\n");
      out.write("         <td>FECHA SOLICITUD</td>\r\n");
      out.write("         <td>FECHA ATENCION</td>\r\n");
      out.write("         <td>FECHA NOTIFICACION</td>\r\n");
      out.write("         <td>ATENDIDO POR</td>\r\n");
      out.write("         <td>ID CURSO</td>\r\n");
      out.write("         <td>SIRA</td>\r\n");
      out.write("     </th></tr>\r\n");
      out.write("  ");

  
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
     
      out.write("\r\n");
      out.write("     <tr><td colspan=\"16\"> Total solicitudes listadas:  ");
      out.print(m );
      out.write("</td></tr>\r\n");
      out.write("\r\n");
      out.write("  ");

 /*
 * <input type="button" name="bbuscar" value="Ver Solicitudes" onClick="nuevoCurso(formSolicitarCurso);">
 */ 
  
      out.write("\r\n");
      out.write("     <tr><td colspan=\"16\" align=\"center\">\r\n");
      out.write("             <a href=\"verSolicitudesPrograma.jsp\">Ver otro programa</a>\r\n");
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
