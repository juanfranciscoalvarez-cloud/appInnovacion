/*
 * Controlador.java
 *
 * Created on 18 de enero de 2006, 12:05
 */

package Control;

import Modelo.*;
import DAO.*;
import java.io.*;
import java.net.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.lang.*;
import java.util.*;
import javax.servlet.jsp.HttpJspPage;


/**
 *
 * @author usuario
 * @version
 */
public class Controlador extends HttpServlet {
    
   private Fachada pantalla_=null;
    /** Initializes the servlet.
     */
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        pantalla_=new Fachada();
    }
    
    /** Destroys the servlet.
     */
    public void destroy() {
        
    }
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        boolean huboError_=false;
        String accion_="";
        String menError_="";
        Object ob_ = request.getAttribute("accion");
        if ( ob_!=null )
            accion_ = ob_.toString();
            if ( accion_.equals(""))
            {    
                ob_ = request.getSession().getAttribute("accion");
                if (ob_==null)
                    return;
                accion_ = ob_.toString();
            }
       System.out.println("accion=" + accion_ + " - " +Modelo.Utilidades.getFechaHoraActual());
        if (accion_.equals("iniciarSesion")) {    
            this.iniciarSesion( request, response);
        }
        else
        if  ( accion_.equals("enviarAtras") ) 
        {
            accion_="";
            ob_ = request.getParameter("pagina");
            if (ob_!=null)
                accion_="JSP/" + ob_.toString();       
        }
        else if  ( accion_.equals("nuevoCursoPrograma") ) 
        {
           this.solicitudNuevoCurso(request, response);       
        }
    
    }
    
   protected void reDirecciona(HttpServletRequest request,
    HttpServletResponse response,String pDireccion)
    throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        System.out.println("redireccioanndo a "  + pDireccion);
        RequestDispatcher rd = request.getRequestDispatcher(pDireccion);
        rd.forward( request, response );
    }

   
    /**
     * Construye un a página y redirecciona a través de javascritp
     *
     **/
    protected void responder ( HttpServletResponse response
    ,String pDireccion )
    //throws ServletException, IOException
    {     
        try
        {
            response.setContentType ("text/html");
            PrintWriter out = response.getWriter ();
            out.println ("<html>");
            out.println ("<head>");
            out.println ("<TITLE>Redireccionamiento rapido</TITLE>");
            out.println ("<SCRIPT LANGUAGE=\"JavaScript\">");
            out.println ("location.href='"+pDireccion+"';");
            out.println ("</SCRIPT>");
            out.println ("</head>");
            out.println ("<body>");
            out.println ("</body>");
            out.println ("</html>");
            out.close ();
        }
        catch (Exception exc_)
        {
            System.out.println("Error al intentar responder a " + pDireccion + ": " +
                    exc_.getMessage());
        }
            
    }
     protected void enviarAtras(HttpServletResponse response ) //   throws ServletException, IOException
    {     
        response.setContentType ("text/html");
        PrintWriter out=null;
        try
        {
            out = response.getWriter ();    
            out.println ("<html>");
            out.println ("<head>");
            out.println ("<TITLE>Redireccionamiento atras</TITLE>");
            out.println ("<SCRIPT LANGUAGE=\"JavaScript\">");
            out.println ("javascript:history.back();");
            out.println ("</SCRIPT>");
            out.println ("</head>");
            out.println ("<body>");
            out.println ("</body>");
            out.println ("</html>");
            out.close ();
        }
        catch (Exception exc_)
        {
            System.out.println("Error al intentar enviarAtras " + exc_.getMessage());
            
        }

        
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }
    
    /** Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }
    
    /** Returns a short description of the servlet.
     */
    public String getServletInfo() {
        return "Short description";
    }
     /**
      *  Inicia la sesión
      @param HttpServletRequest
      @param HttpServletResponse
      **/
    public void iniciarSesion(HttpServletRequest pRequest, HttpServletResponse pResponse)
    {
        String user_="", password_="";
        String mensaje_;
        if ( pRequest.getParameter("login")!=null )
            user_ = pRequest.getParameter("login");
        if ( pRequest.getParameter("password")!=null )
            password_ = pRequest.getParameter("password");
        mensaje_ =  "Usuario " + user_ + " o password inválidos, reintente la operación.";
      //  System.out.println(mensaje_);
        Usuario  us_ = pantalla_.autenticarUsuario( user_, password_ );
        try {
           if ( us_ == null)
            {
                this.responder(pResponse, "../JSP/iniciarSesion.jsp?men=" + mensaje_ + "");
            }
             else //el usuario está activo y fue validado
                { 
                   HttpSession session_ = pRequest.getSession(true);
                      mensaje_="<BR><BR><BR>Bienvenido al sistema "+ 
                                us_.getNombrePersona()+ ".";
                    session_.setAttribute("usuarioActual",us_ );
                    String ruta_="";
                    if (Utilidades.esRaizAplicacion(pRequest) )
                        ruta_="../JSP/";
                    Object url_= pRequest.getSession().getAttribute("urlAnterior");
                    if ( url_!=null)
                    {  
                        this.responder( pResponse, url_.toString());
                    }    
                       else
                           this.responder(   pResponse, ruta_ + "inicioSSC.jsp?men=" + mensaje_ +  "");
                     //   this.responder(   pResponse, ruta_ + "inicioSiss.jsp?men=" + mensaje_ +  "");
                    pRequest.getSession().removeAttribute("urlAnterior");

         //   this.responder( pResponse, "/JSP/iniciarSesion.jsp?men=" + mensaje_ + "");
           }
        }catch (Exception exc_)
        {
            System.out.println("Hubo un error al intentar iniciar sesión: " + exc_.getMessage());
        }
        finally
        {
        //    System.out.println("mensaje=" + mensaje_);
        }    
            
    }    
      /**
      *  Inicia la sesión
      @param HttpServletRequest
      @param HttpServletResponse
      **/
    public void solicitudNuevoCurso(HttpServletRequest pRequest, HttpServletResponse pResponse)
    {
         //    System.out.println("listones --");   
        try
         {
            this.reDirecciona(pRequest, pResponse, "JSP/guardaCursoPrograma.jsp");         
         }catch (Exception exc_)
         {
             System.out.println("error "+ exc_.getMessage());
         }  
   /*     System.out.println("listones");   
         String parametro;
         String prog="";
         String curso="";
         String restaurar="";
         String dgrupos="";
         String coordinador="";
          String obs="";
          String guardar="";

           parametro=pRequest.getParameter("prog");
         if(parametro!=null)
             prog=parametro;
         parametro=pRequest.getParameter("curso");
         if(parametro!=null)
             curso=parametro;
         parametro=pRequest.getParameter("rest");
         if(parametro!=null)
             restaurar=parametro;
         parametro=pRequest.getParameter("grupos");
         if(parametro!=null)
             dgrupos=parametro;
         parametro=pRequest.getParameter("coord");
         if(parametro!=null)
             coordinador=parametro;
         parametro=pRequest.getParameter("obs");
         if(parametro!=null)
             obs=parametro;
         parametro=pRequest.getParameter("guardar");
         if(parametro!=null)
             guardar=parametro;

        System.out.println("listones");

    */
    }

}
