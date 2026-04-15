<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>

<br>
<B><center><img src="../IMAGENES/notificar.jpg" />&nbsp;&nbsp;NOTIFICACION ESTADO SOLICITUD</center></b>
        <%
            Fachada fachada = null;
            fachada = new Fachada();
            int i = 0;

        //     HttpSession sesion= request.getSession();

            String prog = "";
            String solic = "";
            String parametro = request.getParameter("idsol");
            if (parametro != null)
            {
                solic = parametro;
            }

        %>

<%
    String observacion_atencion = "", fecha_notificacion = "",
            id_moodle = "", estado_solicitud = "";
    parametro = request.getParameter("fecha_notificacion");
    if (parametro != null)
    {
        fecha_notificacion = parametro;
    }
    parametro = request.getParameter("observacion_notificacion");
    if (parametro != null)
    {
        observacion_atencion = parametro;
    }

    parametro = request.getParameter("idMoodle");
    if (parametro != null)
    {
        id_moodle = parametro;
    }
    parametro = request.getParameter("estado_solicitud");
    if (parametro != null)
    {
        estado_solicitud = parametro;
    }
    String temp = "";

    Object tempObj_ = request.getSession().getAttribute("usuarioActual");
    Usuario usuario_ = null;
    String nombreUsuario = "";
    if (tempObj_ != null)
    {
        usuario_ = (Usuario) tempObj_;
        nombreUsuario = usuario_.getUserName();
    }
    if (usuario_ == null || !usuario_.getRolUsuario().equals("Administrado"))
    {
        out.println("El usuario no está autorizado para notificar una solicitud.");
    }
    else
    {

        if (request.getMethod().equals("POST")) // debe guardar
        {
            /*     out.println("id=" + solic + "-" + fecha_atencion + "-" +
             fecha_notificacion + "-" + id_moodle + "-" + observacion_atencion+
             "-" + estado_solicitud);
             */
            if (solic.equals("") || fecha_notificacion.equals("") || observacion_atencion.equals(""))
            {
                out.println("<br><strong><b>Información incompleta, no se puede guardar la información.</b></strong>");
                out.println(solic + "." + fecha_notificacion + "." + observacion_atencion);
            }
            else
            {
                fachada.notificarSolicitud(solic, fecha_notificacion, observacion_atencion);
                out.println("<br><strong><b>La solicitud fue modificada.</b></strong>");

             }
%>

<%@include file="verDetalleSolicitud.jsp"  %>
<br> <a href="verSolicitudesPrograma.jsp?prog=todas">Ver todas las solicitudes </a>
<%            
       }
        else
        {
%>

<%@include file="verDetalleSolicitud.jsp"  %>

<%

        ArrayList soliC_ = fachada.getSolicitudCompleta(solic);

        SolicitudGrupos infoSol_;
        if (soliC_.size() < 1)
        {
            out.println("No se puede notificar la solicitud " + solic + " no ha sido atendida o no existe.");

            return;
        } else
        {
            infoSol_ = (SolicitudGrupos) soliC_.get(0);
            if (infoSol_ == null || !infoSol_.getSolicitud().getEstadoSolicitud().equals("A"))
            {
                out.println("No se puede notificar la solicitud " + solic + " no ha sido atendida o no existe.");
                return;
            }

        }
        String numCurso = fachada.getNumCursoDeSolicitud(solic);
        ArrayList dgMoodle = fachada.getInfoGruposYEstudiantesCursoMoodle(numCurso);
        ArrayList moodleInfo_ = null;
        long numE = 0;
        ArrayList<String> correos = new ArrayList<String>();
        //   out.println("<br>Estado del curso "+  numCurso+ "en Moodle:<br>");
        for (int p = 0; p < dgMoodle.size(); p++)
        {
            moodleInfo_ = (ArrayList) dgMoodle.get(p);
            if (!correos.contains(moodleInfo_.get(3)))
            {
                correos.add("" + moodleInfo_.get(3));
            }
        }
        out.println("<br>Correos docentes a notificar curso" +  numCurso+ " : <b>");
        for (int p = 0; p < correos.size(); p++)
        {
            out.print(correos.get(p) + ", ");
        }
        out.println("</b>");
%>

<br>    
<form action="notificarSolicitud.jsp" method="post" name="frmAtencionSolicitud">
    <table width="200" border="0">
        <tr>
            <td><B>NOTIFICACIÓN</B></td>
        </tr>
        <tr>

            <td>
                <input type="hidden" name="idsol" value="<%=solic%>">
                Solicitud: <%=solic%></td>

            <td>Estado : A  </td>
        </tr>
        <tr>
            <td>Fecha Notificaci&oacute;n:</td>
            <td><input name="fecha_notificacion" type="text" size="22" id="fecha_notificacion" value="<%=Utilidades.getFechaHoraActual()%>"></td>
        </tr>
        <tr>
            <td>Observaci&oacute;n notificaci&oacute;n:</td>
            <td><textarea name="observacion_notificacion" cols="70" rows="3" id="observacion_notificacion">Notificado</textarea></td>
        </tr>
    </table>
    <br>
    <input name="enviar" type="submit" value="Guardar">
    &nbsp;   &nbsp;   &nbsp; 
    <input name="enviar2" type="reset" value="Limpiar">

</form>
<%
        } 
      }
   %>        
<BR>
</body>
</html>
