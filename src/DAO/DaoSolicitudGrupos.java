/*
 * DaoSolicitud.java
 *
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
public class DaoSolicitudGrupos {
     Connection conexion_;
    /** Creates a new instance    */
    public DaoSolicitudGrupos(Connection pConexion, boolean n) {
          conexion_=pConexion;
    }
 public DaoSolicitudGrupos()
 {
     
 }
   
    /**
     * Agrega un grupo a la  solicitud 
     * @param pNombrePrograma
     * @param pNroAsig
     * @param pNombreAsignatura
     * @param pFechaSolicitud
     * @param pUsuarioSolicito
     * @param pRestaurar
     * @param pObservaciones
     * @param pGrupo
     * @param pNroIdenCoordinador
     * @return 
     */
      public void crearSolicitudGrupo(String pIdSolicitud,
               String pNroIdenProf, String pNombreProfesor,
               String pEMail, String pGrupo, String pNroSede, 
               String pNombreSede, String pNumeroEstudiantes)
      {
              conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt=null;
        int ins_ = 0;
        String query;
        try {   
            //conexion_ = new Conexion();
            stmt = conexion_.createStatement();
           query="INSERT INTO solicitudes_grupos (nro_iden_profesor," +
                  " nombre_profesor, DIRECCION_MAIL_UPTC, grupo, "
                   + "nro_sede, nombre_sede, "
                   + "numero_estudiantes, id_solicitud, grupo_moodle)"
                   + " VALUES(";
            query+="'"+ pNroIdenProf +"','"+
                    pNombreProfesor +"','" + 
                      pEMail +"','" + 
                    pGrupo +"','" + 
                    pNroSede +"','" + 
                    pNombreSede +"','" + 
                    pNumeroEstudiantes +"','" + 
                    pIdSolicitud+ "','" + 
                    pGrupo +"')";
        //    System.out.println("sql sg="+ query);
            ins_=stmt.executeUpdate(query);
        }
         catch (SQLException sql) {
            System.out.println("Error insertando  datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt!=null) {
                try {
                    stmt.close();
                    conexion_.close();
             //          System.out.println(" cerro conexion  desde " + this.getClass().getName() );
                }
                catch(SQLException sql) {
                    sql.getMessage();
                    System.out.println("Error cerrando stmt");
                }
            }
        }
      } 
 
/** 
 *  Retorna el siguiente número de solicitud
 *
 **/
public long getSecuenciaSolicitud()
   {
           conexion_= ConexionSolicitudes.getConexionSCCFesad();
      Statement stmt_=null;
      ResultSet rset_; 
      long nroSec_=0;
       try
        { 
            stmt_=conexion_.createStatement();
            rset_ = stmt_.executeQuery("SELECT MAX(id_solicitud)as nro from solicitudes;");        
            
           while(rset_.next())
            {
                nroSec_ = rset_.getLong("nro");
           }
                nroSec_= nroSec_+1;
       }
     catch (SQLException sql) {
            System.out.println("Error generando secuencia" + sql.getMessage() );
            sql.printStackTrace();
        }
       finally {
           try
           {
            stmt_.close();
            conexion_.close();
    //        System.out.println(" cerro conexion  desde " + this.getClass().getName() );
           }catch (Exception ex)
           {
                        System.out.println("Error al intentar cerrar desde " + this.getClass().getName() + " err: " +ex.getMessage());

           }
       }
   return nroSec_;
    }
/**  
 * Devuelve el listado de inforamción de la solicitud
 * @param pIdSolicitud
 * @return 
 */
public ArrayList<SolicitudGrupos> getSolicitudCompleta(String pIdSolicitud)
   {
           conexion_= ConexionSolicitudes.getConexionSCCFesad();
      Statement stmt_=null;
      ResultSet rset_; 
      long nroSec_=0;
      Solicitud sol_=null;
      ArrayList <SolicitudGrupos> solicitudes_ =new ArrayList<SolicitudGrupos>();
      SolicitudGrupos sg_=null;
      String query_="";
       try
        { 
            stmt_=conexion_.createStatement();
            query_="SELECT * from v_solicitudes_cg WHERE id_solicitud='" + pIdSolicitud + "' "+
                    " ORDER BY grupo, nombre_sede, nombre_profesor ";
         System.out.println("rec solicitudgrupos= " + query_);
            rset_ = stmt_.executeQuery(query_);        
            //rset_.getString("fecha_notificacion");//pendiente fecha de notificacion
           while(rset_.next())
            {
                
                        sol_ =new Solicitud( rset_.getLong("id_solicitud"), rset_.getString("nombre_programa") ,
                        rset_.getString("codigo_asignatura") ,rset_.getString("nombre_asignatura") ,
                        rset_.getString("estado_solicitud") ,rset_.getString("nro_iden_coordinador") ,
                        rset_.getString("nombre_coordinador") ,rset_.getString("observaciones_solicitud") ,
                        rset_.getString("restaurar") ,rset_.getString("usuario_solicito") ,
                        rset_.getString("fecha_solicitud"),rset_.getString("fecha_atencion"),
                        rset_.getString("fecha_notificacion"), rset_.getString("usuario_atendio"),
                        rset_.getString("observacion_atencion"), rset_.getString("observacion_notificacion"),
                        rset_.getString("id_curso_moodle"));
                        sol_.setTodosLosGrupos( rset_.getString("todos_los_grupos"));
                        
                sg_=new SolicitudGrupos(sol_, rset_.getString("nro_iden_profesor") ,
                        rset_.getString("nombre_profesor"), rset_.getString("DIRECCION_MAIL_UPTC"), 
                        rset_.getString("grupo"), rset_.getString("nro_sede"), 
                        rset_.getString("nombre_sede"), rset_.getString("numero_estudiantes"));
                solicitudes_.add(sg_);
           }
       }
     catch (SQLException sql) {
            System.out.println("Error generando secuencia" + sql.getMessage() );
          //  sql.printStackTrace();
        }
         finally {
           try
           {
            stmt_.close();
            conexion_.close();
   //         System.out.println(" cerro conexion  desde " + this.getClass().getName() );
           }catch (Exception ex)
           {
                        System.out.println("Error al intentar cerrar desde " + this.getClass().getName() + " err: " +ex.getMessage());

           }
       }
       return solicitudes_;
    }

/**  
 * Devuelve el listado de inforamción de la solicitud
 * @param pIdSolicitud
 * @return 
 */
public String getNumCursoDeSolicitud(String pIdSolicitud)
   {
           conexion_= ConexionSolicitudes.getConexionSCCFesad();
      Statement stmt_=null;
      ResultSet rset_; 
      String nroSol_="0";
   //   ArrayList <SolicitudGrupos> solicitudes_ =new ArrayList<SolicitudGrupos>();
      String query_="";
       try
        { 
            stmt_=conexion_.createStatement();
            query_="SELECT * from solicitudes WHERE id_solicitud='" + pIdSolicitud + "' ";
            System.out.println("sql num curso: " + query_);
            rset_ = stmt_.executeQuery(query_);        
            //rset_.getString("fecha_notificacion");//pendiente fecha de notificacion
           while(rset_.next())
            {
                
                nroSol_= rset_.getString("id_curso_moodle");
           }
       }
     catch (SQLException sql) {
            System.out.println("Error generando secuencia" + sql.getMessage() );
          //  sql.printStackTrace();
        }
         finally {
           try
           {
            stmt_.close();
            conexion_.close();
   //         System.out.println(" cerro conexion  desde " + this.getClass().getName() );
           }catch (Exception ex)
           {
                        System.out.println("Error al intentar cerrar desde " + this.getClass().getName() + " err: " +ex.getMessage());

           }
       }
       return nroSol_;
    }


}

