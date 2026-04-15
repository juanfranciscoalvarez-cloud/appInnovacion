package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Modelo.*;
import java.text.*;
import java.util.*;
import Control.Controlador;

public final class guardaCursoPrograma_jsp extends org.apache.jasper.runtime.HttpJspBase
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
 
    Fachada fachada=null;
    fachada=new Fachada();
    int i=0;

//     HttpSession sesion= request.getSession();

long numSolicitud_ =0;
 String prog="";
 String curso="";
 String restaurar="";
 String dgrupos="";
 String coordinador="";
  String obs="";
  String guardar="", tlg="";
 String parametro=request.getParameter("prog");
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
 parametro=request.getParameter("tlg");
 if(parametro!=null)
     tlg=parametro;
 
Object   tempObj_ =request.getSession().getAttribute("usuarioActual");
    Usuario usuario_=null;
    String nombreUsuario="";
    if (tempObj_!=null)
    {    
        usuario_= (Usuario) tempObj_;
        nombreUsuario= usuario_.getUserName();
    }
 Profesor prof = fachada.getProfesor(coordinador);
  
  String temp="";
 if (  coordinador.equals("") || prog.equals("") || restaurar.equals("") ||
       curso.equals("") || dgrupos.equals("")         )
 {    
     out.println("La información de la solicitud no está completa." +
             "<br>Vuelva atrás en el navegador y reintente la operación.");
  }
 else
  {
           numSolicitud_ = fachada.crearSolicitud(prog, curso, fachada.getNombreAsignatura(prog, curso),
           Utilidades.getFechaHoraActual() , usuario_.getUserName(),
           restaurar, obs, coordinador, tlg);
   
         Vector v= new Vector();
         Vector v2= new Vector();
            
         StringTokenizer cadena=new StringTokenizer(request.getParameter("grupos"));
         String opcion;
         int i_=0;
   
         while(cadena.hasMoreTokens())
         {   
            v.add(cadena.nextToken());
         }
         Asignatura asig=null;
         Object dt;
           //se obtiene la información por grupo
           for (i=0; i<v.size();i++)
           {
               dt= v.get(i);
               temp=dt.toString();
             asig=fachada.getInfoAsignaturaConNumEstudiantes(prog, curso, temp.trim());
             //se agrega cada grupo en la base de datos
                fachada.crearSolicitudGrupo("" + numSolicitud_, asig.getNroIdenProf(),
                     asig.getNombreProfesor(), asig.geteMail(),
                     asig.getGrupo(), asig.getNroSede(),
                     asig.getNombreSede(), asig.getNumEstudiantes());
             }
         response.sendRedirect("verDetalleSolicitud.jsp?idsol=" + numSolicitud_);
            
      }         
 
      out.write("        \r\n");
      out.write(" <BR>\r\n");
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
