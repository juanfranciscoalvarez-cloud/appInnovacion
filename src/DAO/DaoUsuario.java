/*
 * AccesoObjetos.java
 *
 * Created on 14 de diciembre de 2005, 11:28
 */

package DAO;
import Modelo.*;
import java.sql.*;
import java.util.*;
import java.text.*;
import java.lang.*;
import java.util.Date;
import java.sql.Connection;
/**
 *
 * @author usuario
 */
public class DaoUsuario {
     Connection conexion_;
    /** Creates a new instance of DaoSede */
    public DaoUsuario(Connection pConexion) {
          conexion_=pConexion;
    }

 
    /**
    *  Verifica la autenticida de un usuario
    *
     * @param pIdentificacion
     * @param pClave
     * @return 
    **/
   public Usuario autenticarUsuario(String pIdentificacion, String pClave)
   {
        Usuario us_=null;
        Usuario result_=null;
        Connection con;
        ConexionSolicitudes conecta = new ConexionSolicitudes();
        con = conecta.getConexionSCCFesad();        
        this.conexion_ =con;
        us_ = this.getUsuario( pIdentificacion );
        if (us_!=null)
        {
          System.out.println("Usuario a verificar " + us_.getNombrePersona()+ "-" + us_.getUserName());
  //         System.out.println("claves : -" + pClave + "-*-" + us_.getClaveUsuario()+"-");
            if ( us_.getClaveUsuario().equals( pClave ))
            {   
                result_= us_;
               // System.out.println("clave autenticada");
            }    
            else
                System.out.println("la clave del usuario no coincide: " + us_.getUserName());
        }
        //conecta.close
        try 
        {
            conexion_.close();
        //    System.out.println(" cerro conexion  desde " + this.getClass().getName() );
 
        } catch (Exception ex)
        {
            System.out.println("Error al intentar cerrar desde " + this.getClass().getName() + " err: " +ex.getMessage());
        }
      //  System.out.println("Devolvió de usuario " + result_ );
         return result_;
   }
   /**
    *  De la lista de usuarios, retorna el especificado
    **/
   public Usuario getUsuario(String pIdentificacion)
  {
      Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        Usuario us_ = null;
        
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query="SELECT username, nombre_persona, clave_usuario, rol_usuario from usuarios where  username='" + 
                        pIdentificacion +"'";
       //     System.out.println(query);
            rset_=stmt_.executeQuery(query);
                if (rset_.next() ) 
                {
                     us_ = new Usuario();
                     us_.setNombrePersona(rset_.getString("nombre_persona"));
                     us_.setRolUsuario(rset_.getString("rol_usuario"));
                     us_.setUserName(rset_.getString("username"));
                     us_.setClaveUsuario(rset_.getString("clave_usuario"));
                     
                }
                if ( rset_.next() )
                    System.out.println("error existe más de un usuario con el mismo número de identificación!");
            
        }
       catch (SQLException sql) {
            System.out.println("Error consultando datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt_!=null) {
                try {
                    stmt_.close();   
              //      System.out.print("cerrando conexxion ***");
                    conexion_.close();
                }
                catch(SQLException sql) {
                    sql.getMessage();
                //    System.out.println("error catch cerrando stmt");
                }
            }
        }
        return us_;      
   }
}
