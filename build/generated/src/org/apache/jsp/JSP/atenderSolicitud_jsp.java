package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;

public final class atenderSolicitud_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList<String>(3);
    _jspx_dependants.add("/JSP/verDetalleSolicitud.jsp");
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
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write(" \r\n");
      out.write("\r\n");
      out.write("\r\n");

    Fachada fachada = null;
    fachada = new Fachada();
    int i = 0;

    //     HttpSession sesion= request.getSession();
    String prog = "";
    String solic = "";
    String parametro = request.getParameter("idsol");
    if (parametro != null) {
        solic = parametro;
    }
    String fecha_atencion = "", observacion_atencion = "", fecha_notificacion = "",
            id_moodle = "", estado_solicitud = "";
    parametro = request.getParameter("fecha_atencion");
    if (parametro != null) {
        fecha_atencion = parametro;
    }
    parametro = request.getParameter("observacion_atencion");
    if (parametro != null) {
        observacion_atencion = parametro;
    }
    /* parametro=request.getParameter("fecha_notificacion");
     if(parametro!=null)
     fecha_notificacion=parametro;
     */
    parametro = request.getParameter("idMoodle");
    if (parametro != null) {
        id_moodle = parametro;
    }
    parametro = request.getParameter("estado_solicitud");
    if (parametro != null) {
        estado_solicitud = parametro;
    }

    String temp = "";

    Object tempObj_ = request.getSession().getAttribute("usuarioActual");
    Usuario usuario_ = null;
    String nombreUsuario = "";
    if (tempObj_ != null) {
        usuario_ = (Usuario) tempObj_;
        nombreUsuario = usuario_.getUserName();
    }
    if (usuario_ == null || !usuario_.getRolUsuario().equals("Administrado")) {
        out.println("El usuario no está autorizado para atender una solicitud.");
    } else if (request.getMethod().equals("POST")) // debe guardar
    {
        /*     out.println("id=" + solic + "-" + fecha_atencion + "-" +
             fecha_notificacion + "-" + id_moodle + "-" + observacion_atencion+
             "-" + estado_solicitud);
         */

        if (solic.equals("") || fecha_atencion.equals("") || id_moodle.equals("")
                || estado_solicitud.equals("")) {
            out.println("<br><strong><b>Información incompleta, no se puede guardar la información.</b></strong>");
        } else {
            fachada.atenderSolicitud(solic, fecha_atencion, usuario_.getUserName(), observacion_atencion,
                    fecha_notificacion, id_moodle, estado_solicitud);
            out.println("<br><strong><b>La solicitud fue modificada.</b></strong>");

      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write(" \r\n");

    Fachada fachadaP = null;
    fachadaP = new Fachada();
    HttpSession sesion = request.getSession();
    String sol = "";
    String esAtencion = "";
    String parametroS = request.getParameter("idsol");
    if (parametroS != null)
    {
        sol = parametroS;
    }
    parametroS = request.getParameter("atencion");
    if (parametroS != null)
    {
        esAtencion = parametroS;
    }
    String nmoodle = "";
    String nombreCortoM = "";
    if (sol.equals(""))
    {
        out.println("<br><br>No se ha proporcionado la información suficiente para mostrar "
                + " la información de la solicitud.");
    } else
    {
        //long ns_ = Long.parseLong(numSolicitud_);
        ArrayList<SolicitudGrupos> listaSol_ = fachadaP.getSolicitudCompleta(sol);
        //    System.out.println("tiotal grupos"  + listaSol_.size());
        if (listaSol_.size() < 1)
        {
            out.println("No se encontró una solicitud con ese número");

        } else
        {
            SolicitudGrupos sg_ = listaSol_.get(0);
            // sg_.getSolicitud().getIdSolicitud();

      out.write("\r\n");
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("    <head>\r\n");
      out.write("        <title>Información de Solicitud de Curso - FESAD</title>\r\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">\r\n");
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
      out.write("            <div align=\"center\">\r\n");
      out.write("                <br>\r\n");
      out.write("                ");

                 if (esAtencion.equals("crear"))
                {
                
      out.write("\r\n");
      out.write("                <span ><strong>MACROPROCESO DOCENCIA</strong></span><br>\r\n");
      out.write("                <span ><strong>PROCESO:  EDUCACION VIRTUAL</strong></span><br>\r\n");
      out.write("                <span ><strong>PROCEDIMIENTO: AULA VIRTUAL</strong></span><br>\r\n");
      out.write("                <br>   <span ><strong>FORMATO SOLICITUD CREACION DE CURSO - FESAD</strong></span><br>\r\n");
      out.write("                <br>\r\n");
      out.write("                <b>   D-EV-P03-F07&nbsp;&nbsp;&nbsp;&nbsp;Versión  02 beta &nbsp;&nbsp;&nbsp;&nbsp;</b><br>\r\n");
      out.write("                <br>\r\n");
      out.write("                2014\r\n");
      out.write("                <br>\r\n");
      out.write("            </div>\r\n");
      out.write("            ");
      }
            
      out.write("   \r\n");
      out.write("            <B>INFORMACIÓN DE LA SOLICITUD</B> </BR>\r\n");
      out.write("            <table width=\"70%\" border=\"0\" align=\"center\" >\r\n");
      out.write("\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Fecha: </td>\r\n");
      out.write("                    <td>\r\n");
      out.write("                        ");
      out.print(sg_.getSolicitud().getFechaSolicitud());
      out.write("\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Número Solicitud : </td>\r\n");
      out.write("                    <td><b>\r\n");
      out.write("                            ");
      out.print(sg_.getSolicitud().getIdSolicitud());
      out.write("</b>\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Solicitado por : </td>\r\n");
      out.write("                    <td>\r\n");
      out.write("                        ");
      out.print(sg_.getSolicitud().getUsuarioSolicito());
      out.write("\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Programa Académico: </td>\r\n");
      out.write("                    <td>\r\n");
      out.write("                        <b>");
      out.print(sg_.getSolicitud().getNombrePrograma());
      out.write("</b>\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr><td align=\"right\">Asignatura:</td>\r\n");
      out.write("                    <td><b> ");
      out.print(sg_.getSolicitud().getCodigoAsignatura());
      out.write(" - ");
      out.print(sg_.getSolicitud().getNombreAsignatura());
      out.write("        <b></td></tr>\r\n");
      out.write("                <tr><td align=\"right\">Coordinador:</td>\r\n");
      out.write("                    <td> ");
      out.print(sg_.getSolicitud().getnombreCoordinador());
      out.write(" </td></tr>\r\n");
      out.write("                <tr><td align=\"right\" ><b>Proceso solicitado:</b></td>\r\n");
      out.write("                    <td style=\"font-weight:  bold\"> \r\n");
      out.write("                        ");

                                String dr_=sg_.getSolicitud().getRestaurar();
                                if (dr_.equals("NO"))
                                {
                                       out.print("Crear curso nuevo en blanco");
                                }
                                else if(dr_.equals("AG"))
                                {
                                       out.print("Agregar grupos solicitados a curso solicitado anteriormente");
                                }
                                else if(dr_.equals("19"))
                                {
                                       out.print("Restaurar curso del semestre anterior sin material interactivo");
                                }
                                else if (dr_.equals("OV"))
                                {
                                       out.print("Restaurar curso con OVA UNICALDAS");
                                }
                                else
                                    {
                                       out.print("Restaurar curso con material interactivo - EDUVIRTUAL");
                                }
                                  
                        
      out.write("        </td></tr>\r\n");
      out.write("                <tr><td align=\"right\">Todos los grupos:</td>\r\n");
      out.write("                    <td > ");
      out.print(sg_.getSolicitud().getTodosLosGrupos());
      out.write("        </td></tr>\r\n");
      out.write("                <tr><td align=\"right\">Observaciones:</td>\r\n");
      out.write("                    <td > ");
      out.print(sg_.getSolicitud().getObservaciones());
      out.write("        </td></tr>\r\n");
      out.write("            </table>\r\n");
      out.write("            <br>\r\n");
      out.write("            <table width=\"75%\" border=\"1\" align=\"center\" >\r\n");
      out.write("                <tr><td align=\"center\" colspan=\"6\"><b>G R U P O S</b></td></tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">GRUPO</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">SEDE</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">DOCENTE</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">CEDULA</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">EMAIL</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">ESTUDIANTES</td>\r\n");
      out.write("                    ");
     int m = 0;
                        long numEst = 0;
                        for (; m < listaSol_.size(); m++)
                        {
                            sg_ = listaSol_.get(m);
                            if(!sg_.getGrupo().equals(""))
                            {
                                out.println("<tr>");
                                out.println("<td align=\"right\">" + sg_.getGrupo() + "</td>");
                                out.println("<td align=\"left\">" + sg_.getSede() + "</td>");
                                out.println("<td align=\"left\">" + sg_.getNombreProfesor() + "</td>");
                                out.println("<td align=\"right\">" + sg_.getNroIdenProf() + "</td>");
                                out.println("<td align=\"left\">" + sg_.geteMail() + "</td>");
                                out.println("<td align=\"center\">" + sg_.getNumEstudiantes() + "</td>");
                                numEst += new Long(sg_.getNumEstudiantes());
                                out.println("</tr>");
                            }
                        }
                        out.println("<tr><td colspan=\"6\" align=\"left\">&nbsp Total Grupos: " + m
                                + ", estudiantes: " + numEst + "</td></tr>");


                    
      out.write("\r\n");
      out.write("            </table>\r\n");
      out.write("            <br> <b> INFORMACIÓN ATENCIÓN Y/O NOTIFICACIÓN</b> <br>   <br>\r\n");
      out.write("            ");


                if (!sg_.getSolicitud().getEstadoSolicitud().equals("S"))
                {

            
      out.write("\r\n");
      out.write("\r\n");
      out.write("            <table width=\"50%\" border=\"1\" align=\"center\" >\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td ><b>Estado</b></td>\r\n");
      out.write("                    <td><b>Fecha Atención</b></td>\r\n");
      out.write("                    <td><b>Atendió</b></td>\r\n");
      out.write("                    <td><b>Observaciones Atención</b></td>\r\n");
      out.write("                    <td><b>Fecha Notificación</b></td>\r\n");
      out.write("                    <td><b>Observacion Notificación</b></td>\r\n");
      out.write("                    <td><b>Curso Moodle</b></td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td> \r\n");
      out.write("                        ");

                            String imgEstado="";
                             //para mostrar el ícono
                            if (sg_.getSolicitud().getEstadoSolicitud().equals("S"))
                            {
                                imgEstado = "<img src=\"../IMAGENES/por_atender.jpg\">";
                            }
                            else
                            {
                                if (sg_.getSolicitud().getEstadoSolicitud().equals("P"))
                                    imgEstado = "<img src=\"../IMAGENES/pendiente.jpg\">";
                               else
                                    if (sg_.getSolicitud().getEstadoSolicitud().equals("N"))
                                       imgEstado = "<img src=\"../IMAGENES/anulada.jpg\">";
                                    else
                                       imgEstado = "<img src=\"../IMAGENES/lista.jpg\">";
                            }    

                            if (sg_.getSolicitud().getEstadoSolicitud().equals("A"))
                            {
                                out.println("Atendida " + imgEstado);
                            } else if (sg_.getSolicitud().getEstadoSolicitud().equals("N"))
                            {
                                out.println("Anulada " + imgEstado);
                            } else if (sg_.getSolicitud().getEstadoSolicitud().equals("P"))
                            {
                                out.println("Pendiente " + imgEstado);
                            }

                            if (sg_.getSolicitud().getIdMoodle() != null)
                            {
                                nmoodle = sg_.getSolicitud().getIdMoodle();
                                CursoMoodle curso = fachadaP.getInfoCursoMoodle(nmoodle);

                                if (curso != null)
                                {
                                    nombreCortoM = curso.getNombreCorto();
                                }
                            }


                        
      out.write("\r\n");
      out.write("                    </td>\r\n");
      out.write("                    <td>");
      out.print(sg_.getSolicitud().getFechaAtendido());
      out.write("</td>\r\n");
      out.write("                    <td>");
      out.print(sg_.getSolicitud().getUsuarioAtendio());
      out.write("</td>\r\n");
      out.write("                    <td>");
      out.print(sg_.getSolicitud().getObservacionAtencion());
      out.write("</td>\r\n");
      out.write("                    ");

                        String fechaNot = sg_.getSolicitud().getFechaNotificacion();
                           
                        String obsNotif = sg_.getSolicitud().getObservacionNotificacion();
                        if (fechaNot == null || fechaNot.equals("null"))
                        {
                            out.println(fechaNot= "<a href=\"notificarSolicitud.jsp?idsol=" + sg_.getSolicitud().getIdSolicitud() + 
                                    "\"><img src=\"../IMAGENES/notificar.jpg\"></a>"); 
                        }
                      /*  else
                        { //muestra la imagen para notificar
                             if (sg_.getSolicitud().getEstadoSolicitud().equals("A"))
                             {
                                
                             } 
                        }*/
                        out.println("<td>" + fechaNot + "</td>");
                        if (obsNotif == null || obsNotif.equals("null"))
                        {
                            obsNotif = "";
                        }
                        out.println("<td>" + obsNotif + "</td>");

                    
      out.write("\r\n");
      out.write("                    <td><a href=\"http://virtual.uptc.edu.co/moodle_app/ver_datos_curso_grupos.php?idcurso=");
      out.print(nmoodle);
      out.write('"');
      out.write('>');
      out.print(nmoodle + " - " + nombreCortoM);
      out.write("</a></td>\r\n");
      out.write("                </tr>\r\n");
      out.write("            </table>\r\n");
      out.write("\r\n");
      out.write("            ");

                   }

                            //se mostrará lo relacioando con notificación
                            ArrayList soliC_ = fachadaP.getSolicitudCompleta(sol);
                            String numCurso = fachadaP.getNumCursoDeSolicitud(sol);
                            ArrayList dgMoodle = fachadaP.getInfoGruposCursoMoodle(numCurso);
                            SolicitudGrupos infoSol_;
                            out.println("</br><b>DATOS DEL CURSO EN MOODLE : " + Utilidades.getFechaHoraActual() + "</b></br><br>");
                            if (dgMoodle.size() < 1)
                            //soliC_.size() < 1)
                            {
                                out.println("No hay información de grupos en Moodle, de la solicitud " + sol + ", o no se pudo identificar. " );
                                

                           //     return;
                            } else
                            {
                                /*                            infoSol_ = (SolicitudGrupos) soliC_.get(0);
                                 if (infoSol_ == null || !infoSol_.getSolicitud().getEstadoSolicitud().equals("A"))
                                 {
                                 out.println("La solicitud " + sol + " no ha sido atendida.");
                                 return;
                                 } else
                                 {
                                 */



                                MoodleInfo moodleInfo_ = null;
                                long numE = 0;
                                ArrayList<String> correos = new ArrayList<String>();
                                //   out.println("<br>Estado del curso "+  numCurso+ "en Moodle:<br>");

                                out.println("<table width=\"60%\" border=\"1\">");
                                out.println("<tr><td>GRUPO</td><td>PROFESOR</td><td>CORREO</td><td>ROL</td><td>ESTUDIANTES</td></tr>");
                                for (int p = 0; p < dgMoodle.size(); p++)
                                {
                                    moodleInfo_ = (MoodleInfo) dgMoodle.get(p);
                                    out.println("<tr><td>" + moodleInfo_.getGrupo() + " </td><td> "
                                            + moodleInfo_.getProfesor() + " </td><td> " + moodleInfo_.getCorreo() + " </td><td> "
                                            + moodleInfo_.getRol() + " </td><td align=\"center\"> " + moodleInfo_.getEstudiantes() + "</td></tr>");
                                    numE += new Long(moodleInfo_.getEstudiantes()).longValue();
                                    if (!correos.contains(moodleInfo_.getCorreo()))
                                    {
                                        correos.add(moodleInfo_.getCorreo());
                                    }
                                    if (p == (dgMoodle.size() - 1))
                                    {
                                        out.println("<tr><td colspan=\"5\">Curso: <b>" + moodleInfo_.getNombreCurso() + " -Nombre corto:"
                                                + moodleInfo_.getNombreCorto() + " - Id: " + moodleInfo_.getIdCurso() + ",</b> Grupos:"
                                                + (p + 1) + ", estudiantes:" + numE + "</b></td></tr>");
                                    }
                                }
                                out.println("</table>");


                                //fin mostrar estado actual             

                            }
                        }


          //          }
                }
            if (esAtencion.equals ("crear"))
                {
            
      out.write("\r\n");
      out.write("                         Guarde este documento, es la solicitud oficial.  Con el número de la solicitud puede averiguar por el creación y/o acceso a los usuarios.\r\n");
      out.write("            ");
   }
          
          //  </body>
          //  </html>
            
      out.write("\r\n");
      out.write("<br><br>\r\n");
      out.write("<B><center><img src=\"../IMAGENES/atender.jpg\" />&nbsp;&nbsp;ACTUALIZACION SOLICITUD .</center></b>\r\n");
      out.write("\r\n");
    }
} else {

      out.write('\r');
      out.write('\n');
      out.write("\r\n");
      out.write("\r\n");
      out.write(" \r\n");

    Fachada fachadaP = null;
    fachadaP = new Fachada();
    HttpSession sesion = request.getSession();
    String sol = "";
    String esAtencion = "";
    String parametroS = request.getParameter("idsol");
    if (parametroS != null)
    {
        sol = parametroS;
    }
    parametroS = request.getParameter("atencion");
    if (parametroS != null)
    {
        esAtencion = parametroS;
    }
    String nmoodle = "";
    String nombreCortoM = "";
    if (sol.equals(""))
    {
        out.println("<br><br>No se ha proporcionado la información suficiente para mostrar "
                + " la información de la solicitud.");
    } else
    {
        //long ns_ = Long.parseLong(numSolicitud_);
        ArrayList<SolicitudGrupos> listaSol_ = fachadaP.getSolicitudCompleta(sol);
        //    System.out.println("tiotal grupos"  + listaSol_.size());
        if (listaSol_.size() < 1)
        {
            out.println("No se encontró una solicitud con ese número");

        } else
        {
            SolicitudGrupos sg_ = listaSol_.get(0);
            // sg_.getSolicitud().getIdSolicitud();

      out.write("\r\n");
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("    <head>\r\n");
      out.write("        <title>Información de Solicitud de Curso - FESAD</title>\r\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">\r\n");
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
      out.write("            <div align=\"center\">\r\n");
      out.write("                <br>\r\n");
      out.write("                ");

                 if (esAtencion.equals("crear"))
                {
                
      out.write("\r\n");
      out.write("                <span ><strong>MACROPROCESO DOCENCIA</strong></span><br>\r\n");
      out.write("                <span ><strong>PROCESO:  EDUCACION VIRTUAL</strong></span><br>\r\n");
      out.write("                <span ><strong>PROCEDIMIENTO: AULA VIRTUAL</strong></span><br>\r\n");
      out.write("                <br>   <span ><strong>FORMATO SOLICITUD CREACION DE CURSO - FESAD</strong></span><br>\r\n");
      out.write("                <br>\r\n");
      out.write("                <b>   D-EV-P03-F07&nbsp;&nbsp;&nbsp;&nbsp;Versión  02 beta &nbsp;&nbsp;&nbsp;&nbsp;</b><br>\r\n");
      out.write("                <br>\r\n");
      out.write("                2014\r\n");
      out.write("                <br>\r\n");
      out.write("            </div>\r\n");
      out.write("            ");
      }
            
      out.write("   \r\n");
      out.write("            <B>INFORMACIÓN DE LA SOLICITUD</B> </BR>\r\n");
      out.write("            <table width=\"70%\" border=\"0\" align=\"center\" >\r\n");
      out.write("\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Fecha: </td>\r\n");
      out.write("                    <td>\r\n");
      out.write("                        ");
      out.print(sg_.getSolicitud().getFechaSolicitud());
      out.write("\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Número Solicitud : </td>\r\n");
      out.write("                    <td><b>\r\n");
      out.write("                            ");
      out.print(sg_.getSolicitud().getIdSolicitud());
      out.write("</b>\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Solicitado por : </td>\r\n");
      out.write("                    <td>\r\n");
      out.write("                        ");
      out.print(sg_.getSolicitud().getUsuarioSolicito());
      out.write("\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td width=\"20%\" align=\"right\" >Programa Académico: </td>\r\n");
      out.write("                    <td>\r\n");
      out.write("                        <b>");
      out.print(sg_.getSolicitud().getNombrePrograma());
      out.write("</b>\r\n");
      out.write("                    </td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr><td align=\"right\">Asignatura:</td>\r\n");
      out.write("                    <td><b> ");
      out.print(sg_.getSolicitud().getCodigoAsignatura());
      out.write(" - ");
      out.print(sg_.getSolicitud().getNombreAsignatura());
      out.write("        <b></td></tr>\r\n");
      out.write("                <tr><td align=\"right\">Coordinador:</td>\r\n");
      out.write("                    <td> ");
      out.print(sg_.getSolicitud().getnombreCoordinador());
      out.write(" </td></tr>\r\n");
      out.write("                <tr><td align=\"right\" ><b>Proceso solicitado:</b></td>\r\n");
      out.write("                    <td style=\"font-weight:  bold\"> \r\n");
      out.write("                        ");

                                String dr_=sg_.getSolicitud().getRestaurar();
                                if (dr_.equals("NO"))
                                {
                                       out.print("Crear curso nuevo en blanco");
                                }
                                else if(dr_.equals("AG"))
                                {
                                       out.print("Agregar grupos solicitados a curso solicitado anteriormente");
                                }
                                else if(dr_.equals("19"))
                                {
                                       out.print("Restaurar curso del semestre anterior sin material interactivo");
                                }
                                else if (dr_.equals("OV"))
                                {
                                       out.print("Restaurar curso con OVA UNICALDAS");
                                }
                                else
                                    {
                                       out.print("Restaurar curso con material interactivo - EDUVIRTUAL");
                                }
                                  
                        
      out.write("        </td></tr>\r\n");
      out.write("                <tr><td align=\"right\">Todos los grupos:</td>\r\n");
      out.write("                    <td > ");
      out.print(sg_.getSolicitud().getTodosLosGrupos());
      out.write("        </td></tr>\r\n");
      out.write("                <tr><td align=\"right\">Observaciones:</td>\r\n");
      out.write("                    <td > ");
      out.print(sg_.getSolicitud().getObservaciones());
      out.write("        </td></tr>\r\n");
      out.write("            </table>\r\n");
      out.write("            <br>\r\n");
      out.write("            <table width=\"75%\" border=\"1\" align=\"center\" >\r\n");
      out.write("                <tr><td align=\"center\" colspan=\"6\"><b>G R U P O S</b></td></tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">GRUPO</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">SEDE</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">DOCENTE</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">CEDULA</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">EMAIL</td>\r\n");
      out.write("                    <td align=\"center\" style=\"font-weight: bold\">ESTUDIANTES</td>\r\n");
      out.write("                    ");
     int m = 0;
                        long numEst = 0;
                        for (; m < listaSol_.size(); m++)
                        {
                            sg_ = listaSol_.get(m);
                            if(!sg_.getGrupo().equals(""))
                            {
                                out.println("<tr>");
                                out.println("<td align=\"right\">" + sg_.getGrupo() + "</td>");
                                out.println("<td align=\"left\">" + sg_.getSede() + "</td>");
                                out.println("<td align=\"left\">" + sg_.getNombreProfesor() + "</td>");
                                out.println("<td align=\"right\">" + sg_.getNroIdenProf() + "</td>");
                                out.println("<td align=\"left\">" + sg_.geteMail() + "</td>");
                                out.println("<td align=\"center\">" + sg_.getNumEstudiantes() + "</td>");
                                numEst += new Long(sg_.getNumEstudiantes());
                                out.println("</tr>");
                            }
                        }
                        out.println("<tr><td colspan=\"6\" align=\"left\">&nbsp Total Grupos: " + m
                                + ", estudiantes: " + numEst + "</td></tr>");


                    
      out.write("\r\n");
      out.write("            </table>\r\n");
      out.write("            <br> <b> INFORMACIÓN ATENCIÓN Y/O NOTIFICACIÓN</b> <br>   <br>\r\n");
      out.write("            ");


                if (!sg_.getSolicitud().getEstadoSolicitud().equals("S"))
                {

            
      out.write("\r\n");
      out.write("\r\n");
      out.write("            <table width=\"50%\" border=\"1\" align=\"center\" >\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td ><b>Estado</b></td>\r\n");
      out.write("                    <td><b>Fecha Atención</b></td>\r\n");
      out.write("                    <td><b>Atendió</b></td>\r\n");
      out.write("                    <td><b>Observaciones Atención</b></td>\r\n");
      out.write("                    <td><b>Fecha Notificación</b></td>\r\n");
      out.write("                    <td><b>Observacion Notificación</b></td>\r\n");
      out.write("                    <td><b>Curso Moodle</b></td>\r\n");
      out.write("                </tr>\r\n");
      out.write("                <tr>\r\n");
      out.write("                    <td> \r\n");
      out.write("                        ");

                            String imgEstado="";
                             //para mostrar el ícono
                            if (sg_.getSolicitud().getEstadoSolicitud().equals("S"))
                            {
                                imgEstado = "<img src=\"../IMAGENES/por_atender.jpg\">";
                            }
                            else
                            {
                                if (sg_.getSolicitud().getEstadoSolicitud().equals("P"))
                                    imgEstado = "<img src=\"../IMAGENES/pendiente.jpg\">";
                               else
                                    if (sg_.getSolicitud().getEstadoSolicitud().equals("N"))
                                       imgEstado = "<img src=\"../IMAGENES/anulada.jpg\">";
                                    else
                                       imgEstado = "<img src=\"../IMAGENES/lista.jpg\">";
                            }    

                            if (sg_.getSolicitud().getEstadoSolicitud().equals("A"))
                            {
                                out.println("Atendida " + imgEstado);
                            } else if (sg_.getSolicitud().getEstadoSolicitud().equals("N"))
                            {
                                out.println("Anulada " + imgEstado);
                            } else if (sg_.getSolicitud().getEstadoSolicitud().equals("P"))
                            {
                                out.println("Pendiente " + imgEstado);
                            }

                            if (sg_.getSolicitud().getIdMoodle() != null)
                            {
                                nmoodle = sg_.getSolicitud().getIdMoodle();
                                CursoMoodle curso = fachadaP.getInfoCursoMoodle(nmoodle);

                                if (curso != null)
                                {
                                    nombreCortoM = curso.getNombreCorto();
                                }
                            }


                        
      out.write("\r\n");
      out.write("                    </td>\r\n");
      out.write("                    <td>");
      out.print(sg_.getSolicitud().getFechaAtendido());
      out.write("</td>\r\n");
      out.write("                    <td>");
      out.print(sg_.getSolicitud().getUsuarioAtendio());
      out.write("</td>\r\n");
      out.write("                    <td>");
      out.print(sg_.getSolicitud().getObservacionAtencion());
      out.write("</td>\r\n");
      out.write("                    ");

                        String fechaNot = sg_.getSolicitud().getFechaNotificacion();
                           
                        String obsNotif = sg_.getSolicitud().getObservacionNotificacion();
                        if (fechaNot == null || fechaNot.equals("null"))
                        {
                            out.println(fechaNot= "<a href=\"notificarSolicitud.jsp?idsol=" + sg_.getSolicitud().getIdSolicitud() + 
                                    "\"><img src=\"../IMAGENES/notificar.jpg\"></a>"); 
                        }
                      /*  else
                        { //muestra la imagen para notificar
                             if (sg_.getSolicitud().getEstadoSolicitud().equals("A"))
                             {
                                
                             } 
                        }*/
                        out.println("<td>" + fechaNot + "</td>");
                        if (obsNotif == null || obsNotif.equals("null"))
                        {
                            obsNotif = "";
                        }
                        out.println("<td>" + obsNotif + "</td>");

                    
      out.write("\r\n");
      out.write("                    <td><a href=\"http://virtual.uptc.edu.co/moodle_app/ver_datos_curso_grupos.php?idcurso=");
      out.print(nmoodle);
      out.write('"');
      out.write('>');
      out.print(nmoodle + " - " + nombreCortoM);
      out.write("</a></td>\r\n");
      out.write("                </tr>\r\n");
      out.write("            </table>\r\n");
      out.write("\r\n");
      out.write("            ");

                   }

                            //se mostrará lo relacioando con notificación
                            ArrayList soliC_ = fachadaP.getSolicitudCompleta(sol);
                            String numCurso = fachadaP.getNumCursoDeSolicitud(sol);
                            ArrayList dgMoodle = fachadaP.getInfoGruposCursoMoodle(numCurso);
                            SolicitudGrupos infoSol_;
                            out.println("</br><b>DATOS DEL CURSO EN MOODLE : " + Utilidades.getFechaHoraActual() + "</b></br><br>");
                            if (dgMoodle.size() < 1)
                            //soliC_.size() < 1)
                            {
                                out.println("No hay información de grupos en Moodle, de la solicitud " + sol + ", o no se pudo identificar. " );
                                

                           //     return;
                            } else
                            {
                                /*                            infoSol_ = (SolicitudGrupos) soliC_.get(0);
                                 if (infoSol_ == null || !infoSol_.getSolicitud().getEstadoSolicitud().equals("A"))
                                 {
                                 out.println("La solicitud " + sol + " no ha sido atendida.");
                                 return;
                                 } else
                                 {
                                 */



                                MoodleInfo moodleInfo_ = null;
                                long numE = 0;
                                ArrayList<String> correos = new ArrayList<String>();
                                //   out.println("<br>Estado del curso "+  numCurso+ "en Moodle:<br>");

                                out.println("<table width=\"60%\" border=\"1\">");
                                out.println("<tr><td>GRUPO</td><td>PROFESOR</td><td>CORREO</td><td>ROL</td><td>ESTUDIANTES</td></tr>");
                                for (int p = 0; p < dgMoodle.size(); p++)
                                {
                                    moodleInfo_ = (MoodleInfo) dgMoodle.get(p);
                                    out.println("<tr><td>" + moodleInfo_.getGrupo() + " </td><td> "
                                            + moodleInfo_.getProfesor() + " </td><td> " + moodleInfo_.getCorreo() + " </td><td> "
                                            + moodleInfo_.getRol() + " </td><td align=\"center\"> " + moodleInfo_.getEstudiantes() + "</td></tr>");
                                    numE += new Long(moodleInfo_.getEstudiantes()).longValue();
                                    if (!correos.contains(moodleInfo_.getCorreo()))
                                    {
                                        correos.add(moodleInfo_.getCorreo());
                                    }
                                    if (p == (dgMoodle.size() - 1))
                                    {
                                        out.println("<tr><td colspan=\"5\">Curso: <b>" + moodleInfo_.getNombreCurso() + " -Nombre corto:"
                                                + moodleInfo_.getNombreCorto() + " - Id: " + moodleInfo_.getIdCurso() + ",</b> Grupos:"
                                                + (p + 1) + ", estudiantes:" + numE + "</b></td></tr>");
                                    }
                                }
                                out.println("</table>");


                                //fin mostrar estado actual             

                            }
                        }


          //          }
                }
            if (esAtencion.equals ("crear"))
                {
            
      out.write("\r\n");
      out.write("                         Guarde este documento, es la solicitud oficial.  Con el número de la solicitud puede averiguar por el creación y/o acceso a los usuarios.\r\n");
      out.write("            ");
   }
          
          //  </body>
          //  </html>
            
      out.write("\r\n");
      out.write("<br><br>\r\n");
      out.write("<B><center><img src=\"../IMAGENES/atender.jpg\" />&nbsp;&nbsp;ACTUALIZACION SOLICITUD</center></b>\r\n");
      out.write("<form action=\"atenderSolicitud.jsp\" method=\"post\" name=\"frmAtencionSolicitud\">\r\n");
      out.write("    <table width=\"200\" border=\"0\">\r\n");
      out.write("        <tr>\r\n");
      out.write("            <td>Solicitud:</td>\r\n");
      out.write("            <td>");
      out.print(solic);
      out.write("</td>\r\n");
      out.write("\r\n");
      out.write("        <input type=\"hidden\" name=\"idsol\" value=\"");
      out.print(solic);
      out.write("\">\r\n");
      out.write("        <input type=\"hidden\" name=\"atencion\" value=\"si\">\r\n");
      out.write("        </tr>\r\n");
      out.write("        <tr>\r\n");
      out.write("            <td>Estado Solicitud:</td>\r\n");
      out.write("            <td><select   id=\"estado_solicitud\" name=\"estado_solicitud\">\r\n");
      out.write("                    <option value=\"A\">Atendida</option>\r\n");
      out.write("                    <option value=\"N\">Anulada</option>\r\n");
      out.write("                    <option value=\"S\">Solicitada</option>\r\n");
      out.write("                    <option value=\"P\">Pendiente</option>\r\n");
      out.write("                </select>\r\n");
      out.write("            </td>\r\n");
      out.write("        </tr>\r\n");
      out.write("        <tr>\r\n");
      out.write("            ");

                ArrayList<CursoMoodle> cursosM = fachada.getCursosMoodle();
                CursoMoodle curso_;
            
      out.write("\r\n");
      out.write("            <td><b>Id Curso en Moodle</b></td>\r\n");
      out.write("            <td><select id=\"idMoodle\" name=\"idMoodle\" >\r\n");
      out.write("                    ");

                        if (cursosM.size() < 1) {
                            out.print("<option value=\"0\">No Especificado</option>");
                        } else {
                            for (int j_ = 0; j_ < cursosM.size(); j_++) {
                                curso_ = cursosM.get(j_);
                                out.print("<option value=\"" + curso_.getId() + "\">"
                                        + curso_.getNombreCorto() + " - " + curso_.getNombreLargo()
                                        + " - " + curso_.getId() + "</option>");

                            }
                        }
                    
      out.write("\r\n");
      out.write("                </select>\r\n");
      out.write("            </td>\r\n");
      out.write("        </tr>\r\n");
      out.write("        <tr>\r\n");
      out.write("            <td>Fecha Atenci&oacute;n:</td>\r\n");
      out.write("            <td><input name=\"fecha_atencion\" type=\"text\" size=\"22\" id=\"fecha_atencion\" value=\"");
      out.print(Utilidades.getFechaHoraActual());
      out.write("\"></td>\r\n");
      out.write("        </tr>\r\n");
      out.write("        <tr>\r\n");
      out.write("            <td>Observaci&oacute;n atenci&oacute;n:</td>\r\n");
      out.write("            <td><textarea name=\"observacion_atencion\" cols=\"70\" rows=\"3\" id=\"observacion_atencion\"></textarea></td>\r\n");
      out.write("        </tr>\r\n");
      out.write("    </table>\r\n");
      out.write("    <br>\r\n");
      out.write("    <input name=\"enviar\" type=\"submit\" value=\"Guardar\">\r\n");
      out.write("    &nbsp;   &nbsp;   &nbsp; \r\n");
      out.write("    <input name=\"enviar2\" type=\"reset\" value=\"Limpiar\">\r\n");
      out.write("\r\n");
      out.write("</form>\r\n");

    }

      out.write("        \r\n");
      out.write("<BR>\r\n");
      out.write("</body>\r\n");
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
