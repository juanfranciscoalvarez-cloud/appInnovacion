<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@page import = "Modelo.*"%>

<br>  
<%-- <jsp:useBean id="beanInstanceName" scope="session" class="beanPackage.BeanClassName" /> --%>
        <%-- <jsp:getProperty name="beanInstanceName"  property="propertyName" /> --%>
<% 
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
            
               
      %>
        <a href="iniciarSesion.jsp">Iniciar sesión</a>
        <%
    }
    %>
   