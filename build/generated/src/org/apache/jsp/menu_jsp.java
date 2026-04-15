package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class menu_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("\r\n");
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("    <head><title>Menu</title></head>\r\n");
      out.write("    <body>\r\n");
      out.write("  \r\n");
      out.write("   <a href=\"JSP/insertarSitio.jsp\" target=\"mainFrame\">Insertar Sitio</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarSede.jsp\" target=\"mainFrame\">Insertar Sede</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarDiaNoLaboral.jsp\" target=\"mainFrame\">Insertar Dia No Laboral</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarEmpresa.jsp\" target=\"mainFrame\">Insertar Empresa</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarTurno.jsp\" target=\"mainFrame\">Insertar Turno</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarTipoDocumento.jsp\" target=\"mainFrame\">Insertar Tipo Documento</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarProfesion.jsp\" target=\"mainFrame\">Insertar Profesion</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarTipoUsuario.jsp\" target=\"mainFrame\">Insertar Tipo Usuario</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarArea.jsp\" target=\"mainFrame\">Insertar Area</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarTipoPagoPaciente.jsp\" target=\"mainFrame\">Insertar Tipo Pago Paciente</a> <BR>\r\n");
      out.write("   <a href=\"JSP/insertarDiagnostico.jsp\" target=\"mainFrame\">Insertar Diagnostico</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarProcedimiento.jsp\" target=\"mainFrame\">Insertar Procedimiento</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarTipoLiquidacion.jsp\" target=\"mainFrame\">Insertar Tipo Liquidacion</a>   <BR>\r\n");
      out.write("   <a href=\"JSP/insertarContrato.jsp\" target=\"mainFrame\">Insertar Contrato</a>   <BR>   \r\n");
      out.write("   <a href=\"JSP/insertarOtroProcedimiento.jsp\" target=\"mainFrame\">Insertar Otro Procedimiento</a><BR>\r\n");
      out.write("   <a href=\"JSP/insertarRazonCancelacion.jsp\" target=\"mainFrame\">Insertar Razon cancelacion</a><BR>\r\n");
      out.write("   <a href=\"JSP/insertarProfesional.jsp\" target=\"mainFrame\">Insertar Profesional</a><BR>\r\n");
      out.write("   <a href=\"JSP/insertarPaciente.jsp\" target=\"mainFrame\">Insertar Paciente</a> <BR>\r\n");
      out.write("   <a href=\"JSP/insertarUsuario.jsp\" target=\"mainFrame\">Insertar Usuario</a>  <BR>\r\n");
      out.write("   <a href=\"JSP/insertarConsultorio.jsp\" target=\"mainFrame\">Insertar Consultorio</a>  <BR>\r\n");
      out.write("   <a href=\"JSP/listaEmpresaContrato.jsp\" target=\"mainFrame\">Asignar Procedimientos al Contrato</a> <BR> \r\n");
      out.write("   <a href=\"JSP/listaProfesional.jsp\" target=\"mainFrame\">Asignar Areas al Profesional</a> <BR> \r\n");
      out.write("   <a href=\"JSP/insertarOrdenServicioPos.jsp\" target=\"mainFrame\">Insertar Orden Servicio POS</a>  <BR>\r\n");
      out.write("   <a href=\"JSP/insertarOrdenServicioEstetica.jsp\" target=\"mainFrame\">Insertar Orden Servicio Estetica</a>  <BR>\r\n");
      out.write("   <a href=\"JSP/insertarOtrosProcedimientosDiagnosticos.jsp\" target=\"mainFrame\">Insertar Otros Procedimientos y diagnosticos</a>  \r\n");
      out.write(" \r\n");
      out.write("   \r\n");
      out.write("   \r\n");
      out.write("<P><A href=\"JSP/listaArea.jsp\" target=\"mainFrame\">Lista de Areas<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaUsuario.jsp\" target=\"mainFrame\">Lista de Usuarios<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaUsuario.jsp\"></A>\r\n");
      out.write("   <A href=\"JSP/listaTurno.jsp\" target=\"mainFrame\">Lista de Turnos<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaTipoUsuario.jsp\" target=\"mainFrame\">Lista de Tipo de Usuarios<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaTipoPagoPaciente.jsp\" target=\"mainFrame\">Lista  Tipos pago pacientes<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaTipoLiquidacion.jsp\" target=\"mainFrame\">Lista  Tipos de liquidacion<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaTipoDocumento.jsp\" target=\"mainFrame\">Lista  Tipo de Documentos<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaSitio.jsp\" target=\"mainFrame\">Lista de Sitios</A><br>\r\n");
      out.write("   <A href=\"JSP/listaSede.jsp\" target=\"mainFrame\">Lista de Sedes</A>\r\n");
      out.write("   <A href=\"JSP/listaRazonCancelacion.jsp\"><BR></A>\r\n");
      out.write("   <A href=\"JSP/listaProcedimiento.jsp\" target=\"mainFrame\">Lista de Procedimientos<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaProfesional.jsp\" target=\"mainFrame\">Lista de Profesionales<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaProfesion.jsp\" target=\"mainFrame\">Lista de Profesiones<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaProcedimientoContrato.jsp\" target=\"mainFrame\">Procedimientos Contratos<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaPaciente.jsp\" target=\"mainFrame\">Lista de Pacientes<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaCambioPersona.jsp\" target=\"mainFrame\">Lista Modificar Persona<BR></A>\r\n");
      out.write("   \r\n");
      out.write("   <A href=\"JSP/listaConsultorio.jsp\" target=\"mainFrame\">Lista de Consultorios<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaOtroProcedimiento.jsp\" target=\"mainFrame\">Lista Otros Procedimientos</A><BR>\r\n");
      out.write("   <A href=\"JSP/listaEmpresaContrato.jsp\" target=\"mainFrame\">Lista  Empresas Contratos</A>\r\n");
      out.write("   <A href=\"JSP/listaEmpresa.jsp\" target=\"mainFrame\"><BR>Lista de Empresas</A><BR>\r\n");
      out.write("   <A href=\"JSP/listaDiaNoLaboral.jsp\" target=\"mainFrame\">Lista de dias no laborales<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaDiagnostico.jsp\" target=\"mainFrame\">Lista de Diagnosticos<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaOrdenServicioPos.jsp\" target=\"mainFrame\">Lista de Ordenes de servicio POS<BR></A>\r\n");
      out.write("   <A href=\"JSP/listaOrdenServicioEstetica.jsp\" target=\"mainFrame\">Lista de Ordenes de servicio Estetica<BR></A> \r\n");
      out.write("   <A href=\"JSP/listaContrato.jsp\" target=\"mainFrame\">Lista de Contratos</A><br>\r\n");
      out.write("   <A href=\"JSP/listaParametroSistema.jsp\" target=\"mainFrame\">Lista de Paramtros Sistema</A>\r\n");
      out.write("   <A href=\"JSP/listaReciboCajaPos.jsp\" target=\"mainFrame\">Lista Recibo CajaPos</A>\r\n");
      out.write("   \r\n");
      out.write("   <A href=\"JSP/listaArea.jsp\"></A></P>\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("        ");
      out.write("\r\n");
      out.write("   \r\n");
      out.write(" \r\n");
      out.write("    </body>\r\n");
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
