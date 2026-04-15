/*
 * Utilidades.java
 *
 * Created on 15 de febrero de 2006, 11:18 AM
 *
 * To change this template, choose Tools | Options and locate the template under
 * the Source Creation and Management node. Right-click the template and choose
 * Open. You can then make changes to the template in the Source Editor.
 */

package Control;
import Modelo.OpcionMenu;
import Modelo.ListaMenu;
import javax.servlet.http.HttpServletRequest;
import java.util.Vector;
/**
 *
 * @author Administrador
 */
public class Utilidades {
    
    /** Creates a new instance of Utilidades */
    public Utilidades() {
    }
    /**
     *  Devuelve la ruta donde se invoca la aplicación
     **/
    public static String getRutaActual(HttpServletRequest  pRequest)
    {
         String dir_="";
            dir_=pRequest.getRequestURL().toString();
           dir_ =dir_.substring( 0, dir_.lastIndexOf("/")) + "/" ;
  //          System.out.println("dir Retornada=" + dir_);
            return dir_;
    }
    /**
     * Devuelve el nombre archivo desde el cual se está realizando una petición
     **/
    public static String getArchivoActual(HttpServletRequest  pRequest)
    {
         String dir_="";
            dir_=pRequest.getRequestURL().toString();
           dir_ =dir_.substring( dir_.lastIndexOf("/")+1, dir_.length());
  //          System.out.println("Archivo Retornada=" + dir_);
            return dir_;
    }
     /**
     *  Devuelve verdadero si la petición se está realizando desde la raiz de la aplicación
     **/
    public static boolean esRaizAplicacion(HttpServletRequest  pRequest)
    {
         boolean resultado_=false;
         String dir_="";
            dir_=pRequest.getRequestURL().toString();
           dir_ =dir_.substring( dir_.indexOf(":"), dir_.length()) ;
           dir_ = dir_.substring( dir_.indexOf("/")+1,dir_.length() );
   //          System.out.println("dir Retornada=" + dir_);
           resultado_ = dir_.indexOf("/")<1;
   //         System.out.println("resultado=" + resultado_);

            return resultado_;
    }
    /**
     *  Genera el código del script, según la lista del menu dada
     *
     **/
    public static String creaScriptMenu(Vector pListaMenu, HttpServletRequest pRequest)
    {
        String menu_="";
        menu_ +="<script language=\"JavaScript\">";
        menu_ += "function showToolbar()";
        menu_ += "{";
        menu_ += "menu = new Menu();";
        ListaMenu opMenu_;
        OpcionMenu cOpMenu_; 
        Vector listaOpciones_;
        int i_, j_;
   //     System.out.println("tamaño menu " + pListaMenu.size());
        for ( i_=0; i_< pListaMenu.size(); i_++)
        {
            opMenu_ = (ListaMenu) pListaMenu.get(i_); 
            menu_ += "	menu.addItem(\"o" + i_ + "\",\"" + opMenu_.getAEncabezadoMenu() +
                    "\",\"" + opMenu_.getAEncabezadoMenu() + "\",  null, null);" ;
        }    
        for ( i_=0; i_< pListaMenu.size(); i_++)
        {
            menu_ +=" ";
            opMenu_ = (ListaMenu) pListaMenu.get(i_); 
            listaOpciones_ = opMenu_.getAOpciones();
            if (listaOpciones_==null)
            {   
                continue;
            }   
            for (j_=0; j_< listaOpciones_.size();j_++ )
            {    
                cOpMenu_ = (OpcionMenu) listaOpciones_.get(j_); 
                menu_ +="	menu.addSubItem(\"o" + i_ + "\",\"" + cOpMenu_.getANombreOpcion() +
                        "\",\"" + cOpMenu_.getANombreOpcion() + "\",\"" + Utilidades.getRutaActual( pRequest) + 
                        "" +  cOpMenu_.getAArchivoJSP()+"\",\"_self\" );" ;
            }
         }    

         menu_ +=  " menu.showMenu();";
         menu_ += " }";
         menu_ += " </script>";
        return menu_;
    }
    /**
     *  Devuelve el valor correspondiente si la forma dada está dentro del menú permitido
     *
     **/
    public static boolean formaPermitida(Vector pListaMenu, String pForma)
    {
        boolean permitida_=false;
        ListaMenu opMenu_;
        OpcionMenu cOpMenu_; 
        Vector listaOpciones_;
        int i_, j_;
//        System.out.println("va a revisar "+ pForma);
        if ( pForma.equals("iniciarSesion.jsp") || pForma.equals("inicioSiss.jsp"))
        {    
            permitida_=true;
        }
  //      System.out.println("va a revisar "+ pForma + " permitda= " + permitida_);
        for ( i_=0; i_< pListaMenu.size() && !permitida_ ; i_++)
        {
       //     System.out.println("i=" + i_ + " totoal=" + pListaMenu.size());
            opMenu_ = (ListaMenu) pListaMenu.get(i_); 
            listaOpciones_ = opMenu_.getAOpciones();
            for (j_=0; j_< listaOpciones_.size() && !permitida_ ;j_++ )
            {   
        //        System.out.println("i=" + i_ + " j=" + j_ + " totoal=" + listaOpciones_.size());
                cOpMenu_ = (OpcionMenu) listaOpciones_.get(j_); 
    //            System.out.println("comparando: -" + pForma + "- y -" +
     //                   cOpMenu_.getAArchivoJSP() + "-");
                if ( pForma.equals(cOpMenu_.getAArchivoJSP() ) )
                    permitida_=true;
            }
         } 
      //  System.out.println("va a retornar " + permitida_);
        return permitida_;
    }
}
