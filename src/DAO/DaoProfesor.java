/*
 *muestra docentes editores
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
public class DaoProfesor {
         Connection conexion_;
    /** Creates a new instance of DaoSede */
    public DaoProfesor(Connection pConexion) {
          conexion_=pConexion;
    }
/**
     * Solicita el listado de profesores sin repetir
     * @param pPrograma
     * @param pNroAsignatura
     * @return 
     */
    public ArrayList getProfesoresDeAsignatura(String pPrograma, String pNroAsignatura)
    {
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        ArrayList lista_=new ArrayList();
        String filtro="";
        Profesor prof;
        if (!pPrograma.equals(""))
            filtro=" WHERE nombre_programa='" + pPrograma + "' " +
                    "AND nro_asignatura='"+ pNroAsignatura + "' ";
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query=" select distinct nro_iden_prof, CONCAT(apellido_profesor,' ',"
                     + "nombre_profesor) as profesor, " +
                     "direccion_mail_uptc  from moodlepro" + filtro + " ORDER BY profesor";
      //      System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                prof = new Profesor(rset_.getString("nro_iden_prof"),
                        rset_.getString("profesor"),rset_.getString("direccion_mail_uptc"));
                lista_.add(prof);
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
        
        return  lista_;
    }

/**
 * Devuelve la información del profesor, dada la cédula
 */
public Profesor getProfesor(String pNroIden)
    {
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        String filtro="";
        Profesor prof=null;
            filtro=" WHERE nro_iden_prof='" + pNroIden + "' limit 1  ";
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query=" select nro_iden_prof, CONCAT(apellido_profesor,' ',"
                     + "nombre_profesor) as profesor, " +
                     "direccion_mail_uptc  from moodlepro" + filtro ;
      //      System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                prof = new Profesor(rset_.getString("nro_iden_prof"),
                        rset_.getString("profesor"),rset_.getString("direccion_mail_uptc"));
               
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
        return  prof;
    }
}
