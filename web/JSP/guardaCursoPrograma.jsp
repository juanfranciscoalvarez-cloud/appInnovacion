<%@page import = "Modelo.*" import = "java.text.*" import="java.util.*"%>
<%@page import="Control.Controlador"%> <%@ page session="true"%>
<% 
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
 %>        
 <BR>
</body>
</html>
