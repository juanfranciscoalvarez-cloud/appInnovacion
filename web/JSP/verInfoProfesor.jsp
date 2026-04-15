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
/*    if (objUs != null)
    {
        usuarioS_ = (Usuario) objUs;
    }
    if (usuarioS_ == null || !usuarioS_.getRolUsuario().equals("Administrado"))
    {
        out.println("No tiene privilegios para acceder a los datos de un estudiante.");
        return;
    }
*/
    HttpSession sesion = request.getSession();
    // Vector programas;
    String parametro = "";
    String documento = "";
    String correo = "";
    parametro = request.getParameter("documento");
    if (parametro != null)
    {
        documento = parametro;
    }
    parametro = request.getParameter("email");
    if (parametro != null)
    {
        correo = parametro;
    }



%>
<html>
    <head>
        <title>Ver Actividad Académica Profesor</title>
        <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
        <script language="JavaScript" src="../JSCRIPT/datetimepicker.js"></script>
        <link href="../estilos_siss.css" rel="stylesheet" type="text/css">
        <%@include file="googlea.jsp"%> 
    </head>
    <body>
        <div align="center">
            <%@include file="menu.jsp"%> 
            <br>
            <span class="menInformativo"><strong>CONSULTA DE INFORMACION PROFESOR UPTC - SIRA</strong></span><br>
            <br>
            Fecha Consulta: <%=fachada.getFechaHoraActual()%>
        </div>
        <%
            if (!request.getMethod().equals("POST"))
            {
        %>

        <form action="verInfoProfesor.jsp" method="post" name="form_buscar_profesor">
            <BR>
            <table width="460" align="center" border="0" >

                <tr>
                    <td align="right">NUMERO DE DOCUMENTO DOCENTE:</td>
                    <td><input type="text" name="documento" id="documento" /></td>
                </tr>
                <tr>
                    <td align="right">CORREO ELECTRÓNICO DEL DOCENTE:</td>
                    <td><input type="text" name="email" id="email"/>@uptc.edu.co</td>
                </tr>
            </table>
            <p>
            <center><input type="submit" name="Enviar" id="Buscar" value="Buscar" /></center>
        </p>
    </form>
    <table width="70%" border="0" align="center" >
        <%    } else  //si es post, debe revisarse los parámetros
        {
        %>

        <%
            String tempN_ = "";
            //ya hay solicitudes 
            ArrayList<ProfesorSIRA> listaAP;
            ProfesorSIRA profesor;
            if (documento.equals("") && correo.equals(""))
            {
                out.println("Debe indicar el número de documento o el correo del docente  para poder consultar los datos");
                return;
            } else
            {
                if (!documento.equals(""))
                {
                    listaAP = fachada.getAsignaturasDocenteSIRA(documento, 1);
                } else
                {
                    listaAP = fachada.getAsignaturasDocenteSIRA(correo, 2);
                }

           } 

                int m = 0;
                out.println("<BR><table WIDTH=\"50%\"  align=\"center\"> ");
                for (m = 0; m < listaAP.size(); m++)
                {
                    profesor = listaAP.get(m);
                    if (m == 0)
                    {
                        out.println("<tr><td align=\"center\" COLSPAN=\"3\"> <B>DATOS ACTIVIDAD ACADÉMICA DOCENTE</b></td></tr>");
                        out.println("<tr>");
                        out.println("<td> " + profesor.getDocumentoProfesor() + "</td>");
                        out.println("<td> " + profesor.getApellidoProfesor() + " " + profesor.getNombreProfesor() + "</td>");
                        out.println("<td> " + profesor.getEmail() + "</td>");

                        out.println("</tr><tr>");

                        out.println("</table><br><table  border=\"1\" align=\"center\">");
                        out.println("<tr><td align=\"center\" COLSPAN=\"7\"> <B>INFORMACION ASIGNATURAS</b><BR></td></tr>");

                        out.println("<tr>");
                        out.println("<td><B>CODIGO AS.</B></td>");
                        out.println("<td><B>CODIGO ASIGNATURA</B></td>");
                        out.println("<td><B>GRUPO</B></td>");
                        out.println("<td><B>ESTUDIANTES</B></td>");
                        out.println("<td><B>PROGRAMA ACADEMICO</B></td>");
                        out.println("<td><B>SEDE</B></td>");
                        out.println("<td><B>PERIODO</B></td>");
                        out.println("</tr>");
                    }
                    out.println("<tr>");
                    out.println("<td>" + profesor.getCodigoAsignatura() + "</td>");
                    out.println("<td>" + profesor.getNombreAsignatura() + "</td>");
                    out.println("<td>" + profesor.getGrupo() + "</td>");
                    out.println("<td align=\"right\">" + fachada.getEstudiantesAsignatura(profesor.getCodigoAsignatura(),
                            profesor.getGrupo(), profesor.getNumeroPeriodo()) + "</td>");
                    out.println("<td>" + profesor.getProgramaAcademico() + "</td>");
                    out.println("<td>" + profesor.getNombreSede() + "</td>");
                    out.println("<td>" + profesor.getNumeroPeriodo() + "</td>");
                    out.println("</tr>");
                }
        %>
        <tr><td colspan="7"> <br>Total asignaturas :  <%=m%></td></tr>
    </table>
    <%
            //f =           {
    if (listaAP.size()<1)
    {
            out.println("<BR><BR><b>El docente no tiene información, puede deberse a diversas causas com:<br>");
            out.println("  - El número de documento " + documento + " o el dato suministrado es incorrecto o  No se ha actualizado la actividad en SIRA.<br>");
    }
        
   // )      }
   /*
   * <input type="button" name="bbuscar" value="Ver Solicitudes" onClick="nuevoCurso(formSoli
         taCso);">
   */ 
    %>

    <%
        }//cierra el else si es post
    %>

    <BR>	<BR>
    <BR>

<center> <a href="verInfoProfesor.jsp">Otro Docente</a></center>	<BR>

<%   
//	}
%>
</form>
</body>
</html>
