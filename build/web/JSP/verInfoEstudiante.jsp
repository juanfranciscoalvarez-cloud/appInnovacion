<%@page contentType="text/html"%>
<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<%
    Vector listaCita = null;
    Fachada fachada = null;
    fachada = new Fachada();
    int i = 0;
    Object objUs = request.getSession().getAttribute("usuarioActual");
    Usuario usuarioS_ = null;
    if (objUs != null) {
        usuarioS_ = (Usuario) objUs;
    }
    if (usuarioS_ == null) //|| !usuarioS_.getRolUsuario().equals("Administrado"))
    {
        out.println("No tiene privilegios para acceder a los datos de un estudiante.");
        return;
    }

    HttpSession sesion = request.getSession();
    Vector programas;
    String codEstudiante = "";
    String emailEstudiante = "";
    String docEstudiante = "";
    int filtro;

    filtro = 0;
    /**
     * Se valida por que párametro va a realizar la busqueda en la base de datos
     * de SIRA
     *
     * @Miguel Cortez @Juan Alvarez
     */
    if (request.getParameter("codigo") != null && !request.getParameter("codigo").isEmpty() ) {
        codEstudiante = request.getParameter("codigo");
        filtro = 1;
    } else if (request.getParameter("email") != null && !request.getParameter("email").isEmpty()) {
        emailEstudiante = request.getParameter("email");
        filtro = 2;
    } else if (request.getParameter("documento") != null && !request.getParameter("documento").isEmpty()) {
        docEstudiante = request.getParameter("documento");
        filtro = 3;
    }


%>
<html>
    <head>
        <title>Ver Información Estudiante</title>
        <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

        <script language="JavaScript" src="../JSCRIPT/datetimepicker.js"></script>
        <link href="../estilos_siss.css" rel="stylesheet" type="text/css">
        <%@include file="googlea.jsp"%> 
    </head>
    <body>
        <div align="center">
            <%@include file="menu.jsp"%> 
            <br>
            <span class="menInformativo"><strong>CONSULTA DE INFORMACION ESTUDIANTE UPTC - SIRA</strong></span><br>
            <br>
            Fecha Consulta: <%=fachada.getFechaHoraActual()%>
        </div>
        <%
            if (!request.getMethod().equals("POST")) {
        %>
        <BR> 
        <form action="verInfoEstudiante.jsp" method="post" name="form_buscar_estudiante">
            <table width="460" align="center" border="0" >
                <tr>
                    <td width="252" align="right">CODIGO ESTUDIANTE:</td>
                    <td width="192"><label for="codigo"></label>
                        <input type="text" name="codigo" id="codigo" /></td>
                </tr>
                
                <!--Alfredo se agrega caja para pedir correo-->
                <tr>
                    <td align="right">CORREO:</td>
                    <td><input type="text" name="email" id="email"/>@uptc.edu.co</td>
                </tr>
                <!--Se agrega campo para buscar por número de documento-->
                <tr>
                    <td align="right">NÚMERO DE DOCUMENTO:</td>
                    <td><input type="text" name="documento" id="documento" /></td>
                </tr>
                <!-- Alfredo finaliza cambios-->
            </table>
            <p>
            <center><input type="submit" name="Enviar" id="Buscar" value="Buscar" /></center>
        </p>
    </form>
    <table width="70%" border="0" align="center" >
        <%
        } else //si es post, debe revisarse los parámetros
        {
        %>

        <%
            String tempN_ = "";
            //ya hay solicitudes 

            if (codEstudiante.equals("") && emailEstudiante.equals("") && docEstudiante.equals("")) {
                out.println("Debe indicar un código, correo o número de documento para poder consultar los datos");
                return;
            }

            ArrayList<EstudianteSIRA> listaE = new ArrayList();

            switch (filtro) {
                case 1:
                    listaE = fachada.getAsignaturasEstudianteSIRA(codEstudiante, 1);
                    break;
                case 2:
                    listaE = fachada.getAsignaturasEstudianteSIRA(emailEstudiante, 2);
                    break;
                case 3:
                    listaE = fachada.getAsignaturasEstudianteSIRA(docEstudiante, 3);
                    break;
                default:
                    break;
            }

            EstudianteSIRA estudiante;
            int m = 0;
            out.println("<BR><table WIDTH=\"50%\" align=\"center\"> ");
            for (m = 0; m < listaE.size(); m++) {
                estudiante = listaE.get(m);
                if (m == 0) {
                    out.println("<tr><td align=\"center\" COLSPAN=\"4\"> <B>DATOS BASICOS ESTUDIANTE</b></td></tr>");
                    out.println("<tr>");
                    out.println("<td>" + estudiante.getCodigoEstudiante() + "</td>");
                    out.println("<td>" + estudiante.getNombreEstudiante() + "</td>");
                    out.println("<td>" + estudiante.getApellidoEstudiante() + "</td>");
                    out.println("<td>" + estudiante.getEmail() + "</td>");
                    if (usuarioS_.getRolUsuario().equals("Administrado")) {
                        out.println("<td>" + estudiante.getDocumentoEstudiante() + "</td>");
                    }
                    out.println("</tr><tr>");
                    out.println("<td align=\"center\" colspan=\"4\"><br>" + estudiante.getProgramaAcademico() + " - " + estudiante.getNombreFacultad() + "</td>");

                    out.println("</table><br><table  border=\"1\" align=\"center\">");
                    out.println("<tr><td align=\"center\" COLSPAN=\"6\"> <B>INFORMACION ASIGNATURAS</b><BR></td></tr>");

                    out.println("<tr>");
                    out.println("<td>CODIGO AS.</td>");
                    out.println("<td>CODIGO ASIGNATURA</td>");
                    out.println("<td>GRUPO</td>");
                    out.println("<td>SEDE</td>");
                    out.println("<td>PERIODO</td>");
                    out.println("<td>ESTADO</td>"); //Agrega Alfredo
                    out.println("</tr>");
                }
                out.println("<tr>");
                out.println("<td>" + estudiante.getCodigoAsignatura() + "</td>");
                out.println("<td>" + estudiante.getNombreAsignatura() + "</td>");
                out.println("<td>" + estudiante.getGrupo() + "</td>");
                out.println("<td>" + estudiante.getNombreSede() + "</td>");
                out.println("<td>" + estudiante.getNumeroPeriodo() + "</td>");
                out.println("<td>" + estudiante.getEstado() + "</td>"); //Agrega Alfredo
                out.println("</tr>");
            }
        %>
        <tr><td colspan="6"> <br>Total asignaturas :  <%=m%></td></tr>
    </table>
    <%
        if (m == 0) {
            out.println("<BR><BR><b>El estudiante no tiene información, puede deberse a diversas causas como:</b><br>");
            out.println("  - Estudiante no matriculado<br>");
            out.println("  - Código o número de documento incorrecto o no existente<br>");
            out.println("  - Estudiante sin asignaturas inscritas<br>");
            out.println("  - Estudiante con terminación académica<br>");
        }
        /*
   * <input type="button" name="bbuscar" value="Ver Solicitudes" onClick="nuevoCurso(formSolicitarCurso);">
         */
    %>

    <%
        }//cierra el else si es post
    %>

    <BR>	<BR>
    <BR>

<center> <a href="verInfoEstudiante.jsp">Otro estudiante</a></center>	<BR>

<%
//	}
%>
</form>
</body>
</html>
