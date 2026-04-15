package org.apache.jsp.JSP;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import Control.Utilidades;

public final class iniciarSesion_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList<String>(1);
    _jspx_dependants.add("/JSP/googlea.jsp");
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

      out.write("\r\n");
      out.write("\r\n");
      out.write(" \r\n");
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("<head><title>INICIO DE SESION </title>\r\n");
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
      out.write(" </head>\r\n");
      out.write("<body>\r\n");
      out.write("<div align=center>\r\n");
      out.write("<link href=\"../estilos_siss.css\" rel=\"stylesheet\" type=\"text/css\">\r\n");
      out.write("<p><b>INICIO DE SESION</b></p>\r\n");
 
  String men_= request.getParameter( "men" );
  
 
  session.invalidate();
  
  if ( request.getMethod().equals("POST") )
  {
        request.setAttribute("accion","iniciarSesion"); 
        RequestDispatcher rD_= request.getRequestDispatcher("../Controlador");
        rD_.forward( request, response);
  }
    
    if (men_!=null)
        out.println("<p class=\"menError\">" + men_ + "</p>");

      out.write("\r\n");
      out.write("<div align=center>\r\n");
      out.write("<form name=\"startSession\" action=\"iniciarSesion.jsp\" method=POST>\r\n");
      out.write("<table width=\"67%\" border=\"0\" align=\"center\" class='htabla' >\r\n");
      out.write("<tr>\r\n");
      out.write(" <td width=\"46%\"><div align=\"right\"><b>USUARIO:</b></td>\r\n");
      out.write("<td width=\"54%\">\r\n");
      out.write("<input type=\"text\" size=15 maxlength=15 value=\"\" name=\"login\">  </td> </tr>\r\n");
      out.write("<tr>\r\n");
      out.write(" <td width=\"46%\"><div align=\"right\"><b>CONTRASEÑA:</b></td>\r\n");
      out.write("<td width=\"54%\">\r\n");
      out.write("<input type=\"password\" size=15 maxlength=15 value=\"\" name=\"password\">  </td> </tr>\r\n");
      out.write("<tr>  <td width=\"54%\">&nbsp;</td> \r\n");
      out.write("<td><input type=\"button\" name=\"Submit\" value=\"Iniciar Sesión\" onClick=\"procesarFormulario()\"></td>\r\n");
      out.write("</tr></table>\r\n");
      out.write("<input type=\"hidden\" value=\"iniciarSesion\" name=\"accion\">\r\n");
      out.write("</form><br><br><br>\r\n");
      out.write("\r\n");
      out.write("<script language=\"JavaScript\">\r\n");
      out.write("function procesarFormulario(){ \r\n");
      out.write("    message_ = \"\";\r\n");
      out.write("    element_ = document.startSession.login;\r\n");
      out.write("    if( element_.value==\"\") \r\n");
      out.write("    {   \r\n");
      out.write("        message_ = \" -Identificador de usuario\\n\";\r\n");
      out.write("    }\r\n");
      out.write("    element_ = document.startSession.password;\r\n");
      out.write("    if(  element_.value==\"\" ) \r\n");
      out.write("        message_ = message_ + \" -Contraseña \\n\";\r\n");
      out.write("    if ( message_ == \"\" )\r\n");
      out.write("    {\r\n");
      out.write("        document.startSession.submit();\r\n");
      out.write("    }\r\n");
      out.write("    else\r\n");
      out.write("    {\r\n");
      out.write("        alert( \"Por favor, ingresar el(los) siguiente(s) dato(s):\\n\" + message_ );\r\n");
      out.write("        i_=0;\r\n");
      out.write("        while ( document.startSession[i_++].value!=\"\"){};\r\n");
      out.write("        document.startSession[i_-1].focus();\r\n");
      out.write("        document.startSession[i_-1].select();\r\n");
      out.write("    }\r\n");
      out.write("}\r\n");
      out.write("</script>\r\n");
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
