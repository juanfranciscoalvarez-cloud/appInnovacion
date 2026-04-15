package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;
import Modelo.*;

public final class confirmarCursoPrograma_jsp extends org.apache.jasper.runtime.HttpJspBase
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
 
 
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("<head>\r\n");
      out.write("<title>Confirmar solicitud Curso - FESAD</title>\r\n");
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">\r\n");
      out.write("<script language=\"JavaScript\"> \r\n");
      out.write("function enviar(formulario){\r\n");
      out.write("        document.location.href=\"guardaCursoPrograma.jsp?prog=\"+formulario.prog.value +\r\n");
      out.write("            \"&grupos=\" + formulario.grupos.value + \r\n");
      out.write("            \"&obs=\" + formulario.obs.value + \r\n");
      out.write("            \"&coord=\" + formulario.coord.value + \r\n");
      out.write("            \"&rest=\" + formulario.restaurar.value +\r\n");
      out.write("            \"&curso=\" + formulario.curso.value +\r\n");
      out.write("            \"&guardar=S\" + \r\n");
      out.write("            \"&tlg=\" + formulario.tlg.value; \r\n");
      out.write("    \r\n");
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
      out.write("   <span class=\"menInformativo\"><strong>CONFIRMAR SOLICITUD DE CURSO - FESAD</strong></span><br>\r\n");
      out.write("   <br>\r\n");
      out.write(" </div>\r\n");
      out.write("  <form name=\"formSolicitarCurso\" method=\"post\" action=\"confirmarCursoPrograma.jsp\">\r\n");
      out.write("<table width=\"70%\" border=\"0\" align=\"center\" >\r\n");
      out.write("  <tr>\r\n");
      out.write("    <td width=\"20%\" align=\"right\" >Programa Académico: </td>\r\n");
      out.write("   <td>\r\n");
      out.write("       ");
      out.print(prog);
      out.write("\r\n");
      out.write("   </td>\r\n");
      out.write("  </tr>\r\n");
      out.write("  <tr><td align=\"right\">Asignatura:</td>\r\n");
      out.write("      <td> ");
      out.print(curso);
      out.write(" - ");
      out.print(fachada.getNombreAsignatura(prog,curso));
      out.write("        </td></tr>\r\n");
      out.write("<tr><td align=\"right\">Coordinador:</td>\r\n");
      out.write("    <td> ");
      out.print(prof.getNombreProfesor());
      out.write(" </td></tr>\r\n");
      out.write("<tr><td align=\"right\">Proceso Solicitado:</td>\r\n");
      out.write("    <td style=\"font-weight:  bold\"> ");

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
                                  
            
            
      out.write("        </td></tr>\r\n");
      out.write("<tr><td align=\"right\">Matricular todos los grupos a este curso:</td>\r\n");
      out.write("    <td style=\"font-weight:  bold\"> ");

              if (tlg.equals("N"))
                                {
                                       out.print("No, sólo los especificados.");   
                                }
                                else 
                                {
                                      out.print("Sí, todos los que tengan estudiantes");
                          

                                }
                                  
            
            
      out.write("        </td></tr>\r\n");
      out.write("<tr><td align=\"right\">Observaciones:</td>\r\n");
      out.write("    <td > ");
      out.print(obs);
      out.write("        </td></tr>\r\n");
      out.write("\r\n");
      out.write("  <input type=\"hidden\" name=\"prog\" value=\"");
      out.print(prog);
      out.write("\">\r\n");
      out.write("  <input type=\"hidden\" name=\"curso\" value=\"");
      out.print(curso);
      out.write("\">\r\n");
      out.write("  <input type=\"hidden\" name=\"restaurar\" value=\"");
      out.print(restaurar);
      out.write("\">\r\n");
      out.write("  <input type=\"hidden\" name=\"coord\" value=\"");
      out.print(coordinador);
      out.write("\">\r\n");
      out.write("  <input type=\"hidden\" name=\"grupos\" value=\"");
      out.print(dgrupos);
      out.write("\">\r\n");
      out.write("  <input type=\"hidden\" name=\"obs\" value=\"");
      out.print(obs);
      out.write("\">\r\n");
      out.write("  <input type=\"hidden\" name=\"atencion\" value=\"crear\">\r\n");
      out.write("  <input type=\"hidden\" name=\"tlg\" value=\"");
      out.print(tlg);
      out.write("\">\r\n");
      out.write(" </td></tr> \r\n");
      out.write("</table>\r\n");
      out.write("  <br>\r\n");
      out.write("  <table width=\"75%\" border=\"0\" align=\"center\" >\r\n");
      out.write("      <tr><td align=\"center\" colspan=\"6\" class=\"htitulo\">Grupos</td></tr>\r\n");
      out.write(" <tr>\r\n");
      out.write("     <td align=\"center\" style=\"font-weight: bold\">GRUPO</td>\r\n");
      out.write("     <td align=\"center\" style=\"font-weight: bold\">SEDE</td>\r\n");
      out.write("     <td align=\"center\" style=\"font-weight: bold\">DOCENTE</td>\r\n");
      out.write("     <td align=\"center\" style=\"font-weight: bold\">CEDULA</td>\r\n");
      out.write("     <td align=\"center\" style=\"font-weight: bold\">EMAIL</td>\r\n");
      out.write("     <td align=\"center\" style=\"font-weight: bold\">ESTUDIANTES</td>\r\n");
      out.write("     ");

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
    
      out.write("\r\n");
      out.write("     <tr><td colspan=\"5\" align=\"center\">\r\n");
      out.write(" <input type=\"button\" name=\"bbuscar\" value=\"Guardar Solicitud\" onClick=\"enviar(formSolicitarCurso);\">\r\n");
      out.write(" &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href=\"#\">Regresar</a>\r\n");
      out.write(" &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href=\"solicitarCursoPrograma.jsp?prog=");
      out.print(prog);
      out.write("\">Cancelar</a>\r\n");
      out.write(" &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <a href=\"solicitarCursoPrograma.jsp\">Otro programa</a>\r\n");
      out.write("     </tr>\r\n");
      out.write("     ");

    //     }
     
      out.write("\r\n");
      out.write("</table>\r\n");
      out.write("\t<BR>\r\n");
      out.write(" ");
   
	}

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
