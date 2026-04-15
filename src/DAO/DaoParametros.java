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
public class DaoParametros {
         Connection conexion_;
    /** Creates a new instance of DaoSede */
    public DaoParametros(Connection pConexion) {
          conexion_=pConexion;
    }
/**
     * Solicita el listado de profesores sin repetir
     * @param pPrograma
     * @param pNroAsignatura
     * @return 
     */
    public  Parametro  getParametros()
    {
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        ArrayList lista_=new ArrayList();
        String filtro="";
        Parametro par_=null;
            filtro=" WHERE id_parametros='1'";
        try {
            
            ConexionSolicitudes.getConexionSCCFesad();
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query=" select * from parametros " + filtro + " ";
      //      System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                par_ = new Parametro(rset_.getString("fecha_actualizacion_moodlepro"),
                        rset_.getString("registros_actualizados_prof"),
                        rset_.getString("fecha_actualizacion_moodlees"),
                        rset_.getString("registros_actualizados_estudiantes"),
                        rset_.getString("mensaje_notificacion"));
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
        
        return  par_;
    }
}

