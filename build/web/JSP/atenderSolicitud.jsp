<%@page contentType="text/html"%>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />

<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>


<%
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
%>

<%@include file="verDetalleSolicitud.jsp" %>
<br><br>
<B><center><img src="../IMAGENES/atender.jpg" />&nbsp;&nbsp;ACTUALIZACION SOLICITUD .</center></b>

<%    }
} else {
%>
<%@include file="verDetalleSolicitud.jsp"  %>
<br><br>
<B><center><img src="../IMAGENES/atender.jpg" />&nbsp;&nbsp;ACTUALIZACION SOLICITUD</center></b>
<form action="atenderSolicitud.jsp" method="post" name="frmAtencionSolicitud">
    <table width="200" border="0">
        <tr>
            <td>Solicitud:</td>
            <td><%=solic%></td>

        <input type="hidden" name="idsol" value="<%=solic%>">
        <input type="hidden" name="atencion" value="si">
        </tr>
        <tr>
            <td>Estado Solicitud:</td>
            <td><select   id="estado_solicitud" name="estado_solicitud">
                    <option value="A">Atendida</option>
                    <option value="N">Anulada</option>
                    <option value="S">Solicitada</option>
                    <option value="P">Pendiente</option>
                </select>
            </td>
        </tr>
        <tr>
            <%
                ArrayList<CursoMoodle> cursosM = fachada.getCursosMoodle();
                CursoMoodle curso_;
            %>
            <td><b>Id Curso en Moodle</b></td>
            <td><select id="idMoodle" name="idMoodle" >
                    <%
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
                    %>
                </select>
            </td>
        </tr>
        <tr>
            <td>Fecha Atenci&oacute;n:</td>
            <td><input name="fecha_atencion" type="text" size="22" id="fecha_atencion" value="<%=Utilidades.getFechaHoraActual()%>"></td>
        </tr>
        <tr>
            <td>Observaci&oacute;n atenci&oacute;n:</td>
            <td><textarea name="observacion_atencion" cols="70" rows="3" id="observacion_atencion"></textarea></td>
        </tr>
    </table>
    <br>
    <input name="enviar" type="submit" value="Guardar">
    &nbsp;   &nbsp;   &nbsp; 
    <input name="enviar2" type="reset" value="Limpiar">

</form>
<%
    }
%>        
<BR>
</body>
</html>