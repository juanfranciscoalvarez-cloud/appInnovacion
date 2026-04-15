/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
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
 * @author Administrador
 */
public class DaoPrograma {
         Connection conexion_;
    /** Creates a new instance of DaoSede */
    public DaoPrograma(Connection pConexion) {
          conexion_=pConexion;
    }
    public Vector getNombresProgramas()
    {
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        Vector programas=new Vector();
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query="SELECT DISTINCT nombre_programa FROM moodlepro " +
                    "WHERE (nombre_facultad LIKE '%DISTANCIA%' " +
                    "AND nombre_programa NOT LIKE '%ESPECIALIZACION%' " +
                    "AND nombre_programa NOT LIKE '%MAESTRIA%') " +
                    "OR (nombre_programa LIKE '%BASICA%' AND nombre_programa NOT LIKE '%ESPECIALIZACION%') " +
                    "OR nro_programa IN (1,2,3,4)" +
                    "ORDER BY nombre_programa";
           // System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                programas.add(rset_.getString(1));
            }        
        }    catch (SQLException sql) {
       //     System.out.println("Error consultando datos" + sql.getMessage() );
            sql.printStackTrace();
        }

        finally {
            if(stmt_!=null) {
                try {
                    stmt_.close();  
                    conexion_.close();
                }
                catch(SQLException sql) {
                    sql.getMessage();
                    System.out.println("error catch cerrando stmt");
                }
            }
        }
        
        return  programas;
    }
            
      /**
    *  De la lista de usuarios, retorna el especificado
    **/
   public Usuario getProgramas(String pIdentificacion)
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
        //    System.out.println(query);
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
                    System.out.println("error existe más de un usuario con el mismo número de identificacion!");
            
        }
       catch (SQLException sql) {
            System.out.println("Error consultando datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt_!=null) {
                try {
                    stmt_.close(); 
                    conexion_.close();
                }
                catch(SQLException sql) {
                    sql.getMessage();
                    System.out.println("error catch cerrando stmt");
                }
            }
        }
        return us_;      
   }
}
