package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import java.util.*;
import Control.Controlador;

public final class verDetalleCurso_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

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
      out.write(" \r\n");
      out.write("\r\n");
      out.write("<br>\r\n");
      out.write("<B><center>&nbsp;&nbsp;ESTADO CURSO EN MOODLE <BR>\r\n");
      out.write("    PROGRAMAS A DISTANCIA Y VIRTUALES</center></b>\r\n");
      out.write("        ");

            Fachada fachada = null;
            fachada = new Fachada();
            int i = 0;

        //     HttpSession sesion= request.getSession();

            String prog = "";
            String curso = "";
            String parametro = request.getParameter("id");
            if (parametro != null)
            {
                curso = parametro;
            }

        
      out.write("\r\n");
      out.write("\r\n");


    
    
        if (request.getMethod().equals("POST")) // debe guardar
       {
            curso = request.getParameter("id");
        }
            /*     out.println("id=" + curso + "-" + fecha_atencion + "-" +
             fecha_notificacion + "-" + id_moodle + "-" + observacion_atencion+
             "-" + estado_solicitud);
             */
            if (curso.equals("") || curso==null || curso.equals("null") )
            {
                out.println("<br><strong><b>Información incompleta, no se puede acceder al curso " + curso + ".</b></strong>");
            }
            else
            {
                ArrayList dgMoodle = fachada.getInfoGruposYEstudiantesCursoMoodle(curso);
                out.println("total cursos " + dgMoodle.size());
                ArrayList moodleInfo_ = null;
                long numE = 0;
                out.print("<table>");
                ArrayList<String> correos = new ArrayList<String>();
                //   out.println("<br>Estado del curso "+  numCurso+ "en Moodle:<br>");
                for (int p = 0; p < dgMoodle.size(); p++)
                {
                    moodleInfo_ = (ArrayList)dgMoodle.get(p);
                    out.println("<tr>");
                    for (int j =0;j<moodleInfo_.size();j++)
                    {
                            out.println("<td>" + moodleInfo_.get(j) + "</td>");
                    }   
                    
/*                    if (!correos.contains(moodleInfo_.getCorreo()))
                    {
                        correos.add(moodleInfo_.getCorreo());
                    }
  */              }
    /*            out.println("<br>Correos docentes a notificar: <b>");
                for (int p = 0; p < correos.size(); p++)
                {
                    out.print(correos.get(p) + ", ");
                }
      */          out.println("</b>");
                out.print("</table>");
                
                               }

      out.write("\r\n");
      out.write("\r\n");
      out.write("<br>    \r\n");
      out.write("<form action=\"verDetalleCurso.jsp\" method=\"post\" name=\"frmAtencionSolicitud\">\r\n");
      out.write("    <table width=\"200\" border=\"0\">\r\n");
      out.write("        <tr>\r\n");
      out.write("\r\n");
      out.write("            <td>\r\n");
      out.write("                id CURSO: </td>\r\n");
      out.write("\r\n");
      out.write("            <td><input name=\"id\" type=\"text\" size=\"22\" id=\"id\" value=\"");
      out.print(curso);
      out.write("\"></td>\r\n");
      out.write("        </tr>\r\n");
      out.write("\r\n");
      out.write("    </table>\r\n");
      out.write("    <br>\r\n");
      out.write("    <input name=\"enviar\" type=\"submit\" value=\"Guardar\">\r\n");
      out.write("    &nbsp;   &nbsp;   &nbsp; \r\n");
      out.write("    <input name=\"enviar2\" type=\"reset\" value=\"Limpiar\">\r\n");
      out.write("\r\n");
      out.write("</form>\r\n");

     //   } 
//      }
       
   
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
