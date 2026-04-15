<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>

<br>
<B><center>&nbsp;&nbsp;ESTADO CURSO EN MOODLE <BR>
    PROGRAMAS A DISTANCIA Y VIRTUALES</center></b>
        <%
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

        %>

<%

    
    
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
%>

<br>    
<form action="verDetalleCurso.jsp" method="post" name="frmAtencionSolicitud">
    <table width="200" border="0">
        <tr>

            <td>
                id CURSO: </td>

            <td><input name="id" type="text" size="22" id="id" value="<%=curso%>"></td>
        </tr>

    </table>
    <br>
    <input name="enviar" type="submit" value="Guardar">
    &nbsp;   &nbsp;   &nbsp; 
    <input name="enviar2" type="reset" value="Limpiar">

</form>
<%
     //   } 
//      }
       
   %>        
<BR>
</body>
</html>