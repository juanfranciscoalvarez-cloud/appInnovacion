<%@page contentType="text/html"%>
<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>
<%
    Fachada fachadaP = null;
    fachadaP = new Fachada();
    HttpSession sesion = request.getSession();
    String sol = "";
    String esAtencion = "";
    String parametroS = request.getParameter("idsol");
    if (parametroS != null)
    {
        sol = parametroS;
    }
    parametroS = request.getParameter("atencion");
    if (parametroS != null)
    {
        esAtencion = parametroS;
    }
    String nmoodle = "";
    String nombreCortoM = "";
    if (sol.equals(""))
    {
        out.println("<br><br>No se ha proporcionado la información suficiente para mostrar "
                + " la información de la solicitud.");
    } else
    {
        //long ns_ = Long.parseLong(numSolicitud_);
        ArrayList<SolicitudGrupos> listaSol_ = fachadaP.getSolicitudCompleta(sol);
        //    System.out.println("tiotal grupos"  + listaSol_.size());
        if (listaSol_.size() < 1)
        {
            out.println("No se encontró una solicitud con ese número");

        } else
        {
            SolicitudGrupos sg_ = listaSol_.get(0);
            // sg_.getSolicitud().getIdSolicitud();
%>

<html>
    <head>
        <title>Información de Solicitud de Curso - FESAD</title>
        <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
        <script language="JavaScript" src="../JSCRIPT/datetimepicker.js"></script>
        <link href="../estilos_siss.css" rel="stylesheet" type="text/css">
        <%@include file="googlea.jsp"%> 
    </head>
    <body>
        <div align="center">
            <%@include file="menu.jsp"%> 
            <div align="center">
                <br>
                <%
                 if (esAtencion.equals("crear"))
                {
                %>
                <span ><strong>MACROPROCESO DOCENCIA</strong></span><br>
                <span ><strong>PROCESO:  EDUCACION VIRTUAL</strong></span><br>
                <span ><strong>PROCEDIMIENTO: AULA VIRTUAL</strong></span><br>
                <br>   <span ><strong>FORMATO SOLICITUD CREACION DE CURSO - FESAD</strong></span><br>
                <br>
                <b>   D-EV-P03-F07&nbsp;&nbsp;&nbsp;&nbsp;Versión  02 beta &nbsp;&nbsp;&nbsp;&nbsp;</b><br>
                <br>
                2014
                <br>
            </div>
            <%      }
            %>   
            <B>INFORMACIÓN DE LA SOLICITUD</B> </BR>
            <table width="70%" border="0" align="center" >

                <tr>
                    <td width="20%" align="right" >Fecha: </td>
                    <td>
                        <%=sg_.getSolicitud().getFechaSolicitud()%>
                    </td>
                </tr>
                <tr>
                    <td width="20%" align="right" >Número Solicitud : </td>
                    <td><b>
                            <%=sg_.getSolicitud().getIdSolicitud()%></b>
                    </td>
                </tr>
                <tr>
                    <td width="20%" align="right" >Solicitado por : </td>
                    <td>
                        <%=sg_.getSolicitud().getUsuarioSolicito()%>
                    </td>
                </tr>
                <tr>
                    <td width="20%" align="right" >Programa Académico: </td>
                    <td>
                        <b><%=sg_.getSolicitud().getNombrePrograma()%></b>
                    </td>
                </tr>
                <tr><td align="right">Asignatura:</td>
                    <td><b> <%=sg_.getSolicitud().getCodigoAsignatura()%> - <%=sg_.getSolicitud().getNombreAsignatura()%>        <b></td></tr>
                <tr><td align="right">Coordinador:</td>
                    <td> <%=sg_.getSolicitud().getnombreCoordinador()%> </td></tr>
                <tr><td align="right" ><b>Proceso solicitado:</b></td>
                    <td style="font-weight:  bold"> 
                        <%
                                String dr_=sg_.getSolicitud().getRestaurar();
                                if (dr_.equals("NO"))
                                {
                                       out.print("Crear curso nuevo en blanco");
                                }
                                else if(dr_.equals("AG"))
                                {
                                       out.print("Agregar grupos solicitados a curso solicitado anteriormente");
                                }
                                else if(dr_.equals("19"))
                                {
                                       out.print("Restaurar curso del semestre anterior sin material interactivo");
                                }
                                else if (dr_.equals("OV"))
                                {
                                       out.print("Restaurar curso con OVA UNICALDAS");
                                }
                                else
                                    {
                                       out.print("Restaurar curso con material interactivo - EDUVIRTUAL");
                                }
                                  
                        %>        </td></tr>
                <tr><td align="right">Todos los grupos:</td>
                    <td > <%=sg_.getSolicitud().getTodosLosGrupos()%>        </td></tr>
                <tr><td align="right">Observaciones:</td>
                    <td > <%=sg_.getSolicitud().getObservaciones()%>        </td></tr>
            </table>
            <br>
            <table width="75%" border="1" align="center" >
                <tr><td align="center" colspan="6"><b>G R U P O S</b></td></tr>
                <tr>
                    <td align="center" style="font-weight: bold">GRUPO</td>
                    <td align="center" style="font-weight: bold">SEDE</td>
                    <td align="center" style="font-weight: bold">DOCENTE</td>
                    <td align="center" style="font-weight: bold">CEDULA</td>
                    <td align="center" style="font-weight: bold">EMAIL</td>
                    <td align="center" style="font-weight: bold">ESTUDIANTES</td>
                    <%     int m = 0;
                        long numEst = 0;
                        for (; m < listaSol_.size(); m++)
                        {
                            sg_ = listaSol_.get(m);
                            if(!sg_.getGrupo().equals(""))
                            {
                                out.println("<tr>");
                                out.println("<td align=\"right\">" + sg_.getGrupo() + "</td>");
                                out.println("<td align=\"left\">" + sg_.getSede() + "</td>");
                                out.println("<td align=\"left\">" + sg_.getNombreProfesor() + "</td>");
                                out.println("<td align=\"right\">" + sg_.getNroIdenProf() + "</td>");
                                out.println("<td align=\"left\">" + sg_.geteMail() + "</td>");
                                out.println("<td align=\"center\">" + sg_.getNumEstudiantes() + "</td>");
                                numEst += new Long(sg_.getNumEstudiantes());
                                out.println("</tr>");
                            }
                        }
                        out.println("<tr><td colspan=\"6\" align=\"left\">&nbsp Total Grupos: " + m
                                + ", estudiantes: " + numEst + "</td></tr>");


                    %>
            </table>
            <br> <b> INFORMACIÓN ATENCIÓN Y/O NOTIFICACIÓN</b> <br>   <br>
            <%

                if (!sg_.getSolicitud().getEstadoSolicitud().equals("S"))
                {

            %>

            <table width="50%" border="1" align="center" >
                <tr>
                    <td ><b>Estado</b></td>
                    <td><b>Fecha Atención</b></td>
                    <td><b>Atendió</b></td>
                    <td><b>Observaciones Atención</b></td>
                    <td><b>Fecha Notificación</b></td>
                    <td><b>Observacion Notificación</b></td>
                    <td><b>Curso Moodle</b></td>
                </tr>
                <tr>
                    <td> 
                        <%
                            String imgEstado="";
                             //para mostrar el ícono
                            if (sg_.getSolicitud().getEstadoSolicitud().equals("S"))
                            {
                                imgEstado = "<img src=\"../IMAGENES/por_atender.jpg\">";
                            }
                            else
                            {
                                if (sg_.getSolicitud().getEstadoSolicitud().equals("P"))
                                    imgEstado = "<img src=\"../IMAGENES/pendiente.jpg\">";
                               else
                                    if (sg_.getSolicitud().getEstadoSolicitud().equals("N"))
                                       imgEstado = "<img src=\"../IMAGENES/anulada.jpg\">";
                                    else
                                       imgEstado = "<img src=\"../IMAGENES/lista.jpg\">";
                            }    

                            if (sg_.getSolicitud().getEstadoSolicitud().equals("A"))
                            {
                                out.println("Atendida " + imgEstado);
                            } else if (sg_.getSolicitud().getEstadoSolicitud().equals("N"))
                            {
                                out.println("Anulada " + imgEstado);
                            } else if (sg_.getSolicitud().getEstadoSolicitud().equals("P"))
                            {
                                out.println("Pendiente " + imgEstado);
                            }

                            if (sg_.getSolicitud().getIdMoodle() != null)
                            {
                                nmoodle = sg_.getSolicitud().getIdMoodle();
                                CursoMoodle curso = fachadaP.getInfoCursoMoodle(nmoodle);

                                if (curso != null)
                                {
                                    nombreCortoM = curso.getNombreCorto();
                                }
                            }


                        %>
                    </td>
                    <td><%=sg_.getSolicitud().getFechaAtendido()%></td>
                    <td><%=sg_.getSolicitud().getUsuarioAtendio()%></td>
                    <td><%=sg_.getSolicitud().getObservacionAtencion()%></td>
                    <%
                        String fechaNot = sg_.getSolicitud().getFechaNotificacion();
                           
                        String obsNotif = sg_.getSolicitud().getObservacionNotificacion();
                        if (fechaNot == null || fechaNot.equals("null"))
                        {
                            out.println(fechaNot= "<a href=\"notificarSolicitud.jsp?idsol=" + sg_.getSolicitud().getIdSolicitud() + 
                                    "\"><img src=\"../IMAGENES/notificar.jpg\"></a>"); 
                        }
                      /*  else
                        { //muestra la imagen para notificar
                             if (sg_.getSolicitud().getEstadoSolicitud().equals("A"))
                             {
                                
                             } 
                        }*/
                        out.println("<td>" + fechaNot + "</td>");
                        if (obsNotif == null || obsNotif.equals("null"))
                        {
                            obsNotif = "";
                        }
                        out.println("<td>" + obsNotif + "</td>");

                    %>
                    <td><a href="http://virtual.uptc.edu.co/moodle_app/ver_datos_curso_grupos.php?idcurso=<%=nmoodle%>"><%=nmoodle + " - " + nombreCortoM%></a></td>
                </tr>
            </table>

            <%
                   }

                            //se mostrará lo relacioando con notificación
                            ArrayList soliC_ = fachadaP.getSolicitudCompleta(sol);
                            String numCurso = fachadaP.getNumCursoDeSolicitud(sol);
                            ArrayList dgMoodle = fachadaP.getInfoGruposCursoMoodle(numCurso);
                            SolicitudGrupos infoSol_;
                            out.println("</br><b>DATOS DEL CURSO EN MOODLE : " + Utilidades.getFechaHoraActual() + "</b></br><br>");
                            if (dgMoodle.size() < 1)
                            //soliC_.size() < 1)
                            {
                                out.println("No hay información de grupos en Moodle, de la solicitud " + sol + ", o no se pudo identificar. " );
                                

                           //     return;
                            } else
                            {
                                /*                            infoSol_ = (SolicitudGrupos) soliC_.get(0);
                                 if (infoSol_ == null || !infoSol_.getSolicitud().getEstadoSolicitud().equals("A"))
                                 {
                                 out.println("La solicitud " + sol + " no ha sido atendida.");
                                 return;
                                 } else
                                 {
                                 */



                                MoodleInfo moodleInfo_ = null;
                                long numE = 0;
                                ArrayList<String> correos = new ArrayList<String>();
                                //   out.println("<br>Estado del curso "+  numCurso+ "en Moodle:<br>");

                                out.println("<table width=\"60%\" border=\"1\">");
                                out.println("<tr><td>GRUPO</td><td>PROFESOR</td><td>CORREO</td><td>ROL</td><td>ESTUDIANTES</td></tr>");
                                for (int p = 0; p < dgMoodle.size(); p++)
                                {
                                    moodleInfo_ = (MoodleInfo) dgMoodle.get(p);
                                    out.println("<tr><td>" + moodleInfo_.getGrupo() + " </td><td> "
                                            + moodleInfo_.getProfesor() + " </td><td> " + moodleInfo_.getCorreo() + " </td><td> "
                                            + moodleInfo_.getRol() + " </td><td align=\"center\"> " + moodleInfo_.getEstudiantes() + "</td></tr>");
                                    numE += new Long(moodleInfo_.getEstudiantes()).longValue();
                                    if (!correos.contains(moodleInfo_.getCorreo()))
                                    {
                                        correos.add(moodleInfo_.getCorreo());
                                    }
                                    if (p == (dgMoodle.size() - 1))
                                    {
                                        out.println("<tr><td colspan=\"5\">Curso: <b>" + moodleInfo_.getNombreCurso() + " -Nombre corto:"
                                                + moodleInfo_.getNombreCorto() + " - Id: " + moodleInfo_.getIdCurso() + ",</b> Grupos:"
                                                + (p + 1) + ", estudiantes:" + numE + "</b></td></tr>");
                                    }
                                }
                                out.println("</table>");


                                //fin mostrar estado actual             

                            }
                        }


          //          }
                }
            if (esAtencion.equals ("crear"))
                {
            %>
                         Guarde este documento, es la solicitud oficial.  Con el número de la solicitud puede averiguar por el creación y/o acceso a los usuarios.
            <%   }
          
          //  </body>
          //  </html>
            %>