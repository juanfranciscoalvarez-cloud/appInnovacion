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
public class DaoSolicitud {
     Connection conexion_;
    /** Creates a new instance    */
    public DaoSolicitud(Connection pConexion, boolean a) {
          conexion_=pConexion;
    }
    public DaoSolicitud()
    {
        
    }
            
   
    /**
     * Agrega una nueva solicitud - los datos básicos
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
      public synchronized  long crearSolicitud(String pNombrePrograma,
               String pNroAsig, 
               String pNombreAsignatura, String pFechaSolicitud, 
               String pUsuarioSolicito, String pRestaurar, 
               String pObservaciones,   String pNroIdenCoordinador)
      {
         conexion_= ConexionSolicitudes.getConexionSCCFesad();
          Statement stmt=null;
        int ins_ = 0;
        long numSolicitud=0;
        String query;
        DaoProfesor dp= new DaoProfesor(this.conexion_);
        Profesor prof= dp.getProfesor(pNroIdenCoordinador);
        try {   
            numSolicitud=this.getSecuenciaSolicitud();
            //conexion_ = new Conexion();
            conexion_= ConexionSolicitudes.getConexionSCCFesad();
            stmt = conexion_.createStatement();
           query="INSERT INTO solicitudes (id_solicitud, nombre_programa," +
                  " codigo_asignatura, nombre_asignatura,"
                   +"nro_iden_coordinador  , "
                   + "nombre_coordinador, estado_solicitud, "
                   + "fecha_solicitud, usuario_solicito, restaurar," +
                   "observaciones_solicitud )"
                   + " VALUES(";
            query+="'"+ numSolicitud +"','"+
                    pNombrePrograma +"','" + 
                      pNroAsig +"','" + 
                    pNombreAsignatura +"','" + 
                    pNroIdenCoordinador +"','" + 
                    prof.getNombreProfesor() +"','" + 
                    "S" +"','" + 
                    pFechaSolicitud +"','" + 
                    pUsuarioSolicito +"','" + 
                    pRestaurar  + "','" + 
                    pObservaciones +"')";
           System.out.println("sql="+ query);
            ins_=stmt.executeUpdate(query);
        }
         catch (SQLException sql) {
             numSolicitud=-1;
            System.out.println("Error insertando  datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt!=null) {
                try {
                    stmt.close();
                    conexion_.close();
                    
                    //conexion_.
                }
                catch(SQLException sql) {
                    sql.getMessage();
                    System.out.println("Error cerrando stmt");
                }
            }
        }
        return numSolicitud;
     } 
        public synchronized  long crearSolicitud(String pNombrePrograma,
               String pNroAsig, 
               String pNombreAsignatura, String pFechaSolicitud, 
               String pUsuarioSolicito, String pRestaurar, 
               String pObservaciones,   String pNroIdenCoordinador, String pTodosLosGrupos)
        {
            
            
           conexion_= ConexionSolicitudes.getConexionSCCFesad();
          Statement stmt=null;
        int ins_ = 0;
        long numSolicitud=0;
        String query;
        DaoProfesor dp= new DaoProfesor(this.conexion_);
        Profesor prof= dp.getProfesor(pNroIdenCoordinador);
        try {   
            numSolicitud=this.getSecuenciaSolicitud();
            //conexion_ = new Conexion();
            conexion_= ConexionSolicitudes.getConexionSCCFesad();
            stmt = conexion_.createStatement();
           query="INSERT INTO solicitudes (id_solicitud, nombre_programa," +
                  " codigo_asignatura, nombre_asignatura,"
                   +"nro_iden_coordinador  , "
                   + "nombre_coordinador, estado_solicitud, "
                   + "fecha_solicitud, usuario_solicito, restaurar," +
                   "observaciones_solicitud, todos_los_grupos )"
                   + " VALUES(";
            query+="'"+ numSolicitud +"','"+
                    pNombrePrograma +"','" + 
                      pNroAsig +"','" + 
                    pNombreAsignatura +"','" + 
                    pNroIdenCoordinador +"','" + 
                    prof.getNombreProfesor() +"','" + 
                    "S" +"','" + 
                    pFechaSolicitud +"','" + 
                    pUsuarioSolicito +"','" + 
                    pRestaurar  + "','" + 
                    pObservaciones  + "','" + 
                    pTodosLosGrupos+"')";
           System.out.println("sql="+ query);
            ins_=stmt.executeUpdate(query);
        }
         catch (SQLException sql) {
             numSolicitud=-1;
            System.out.println("Error insertando  datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt!=null) {
                try {
                    stmt.close();
                    conexion_.close();
                    
                    //conexion_.
                }
                catch(SQLException sql) {
                    sql.getMessage();
                    System.out.println("Error cerrando stmt");
                }
            }
        }
        return numSolicitud;
        }
                
                
   /**
     * Agrega una nueva solicitud - los datos básicos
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
      public   long atenderSolicitud(String idSolicitud,
               String fechaAtencion, 
               String usuario, String observaciones, 
               String fechaNotificacion, String idMoodle,
               String estadoSolicitud)
      {
           conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt=null;
        int ins_ = 0;
        long numSolicitud=0;
        String query;
        try {   
            //conexion_ = new Conexion();
            stmt = conexion_.createStatement();
           query="UPDATE solicitudes SET fecha_atencion='" +
                   fechaAtencion + "', usuario_atendio='" +
                   usuario + "', observacion_atencion='" +
                   observaciones +  "', id_curso_moodle='" +
                   idMoodle + "', estado_solicitud='" +
                   estadoSolicitud +"' WHERE id_solicitud='"+
                   idSolicitud + "'";
            System.out.println("sql="+ query);
            ins_=stmt.executeUpdate(query);
        }
         catch (SQLException sql) {
             numSolicitud=-1;
            System.out.println("Error insertando  datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt!=null) {
                try {
                    stmt.close();
                    conexion_.close();
              
                }
                catch(SQLException sql) {
                    sql.getMessage();
                    System.out.println("Error cerrando stmt");
                }
            }
        }
        return numSolicitud;
     } 
      /**
       * Actualiza la información de la notificación de un curso
       * @param idSolicitud
       * @param fechaNotificacion
       * @param observacionesNotificacion
       * @return 
       */
      public   long notificarSolicitud(String idSolicitud,
               String fechaNotificacion, 
                String observacionesNotificacion)
      {
           conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt=null;
        int ins_ = 0;
        long numSolicitud=0;
        String query;
        try {   
            //conexion_ = new Conexion();
            stmt = conexion_.createStatement();
           query="UPDATE solicitudes SET fecha_notificacion='" +
                   fechaNotificacion + "', observacion_notificacion='" +
                   observacionesNotificacion +"' WHERE id_solicitud='"+
                   idSolicitud + "'";
            System.out.println("sql="+ query);
            ins_=stmt.executeUpdate(query);
        }
         catch (SQLException sql) {
             numSolicitud=-1;
            System.out.println("Error insertando  datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt!=null) {
                try {
                    stmt.close();
                    conexion_.close();
              
                }
                catch(SQLException sql) {
                    sql.getMessage();
                    System.out.println("Error cerrando stmt");
                }
            }
        }
        return numSolicitud;
     } 
/** 
 *  Retorna el siguiente número de solicitud
 *
 **/
public long getSecuenciaSolicitud()
   {
        conexion_= ConexionSolicitudes.getConexionSCCFesad();
      Statement stmt_=null;
      ResultSet rset_=null; 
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
            try {
               rset_.close();
               conexion_.close();
            }catch (Exception exc_)
            {
                System.out.println("Error al intentar cerrar");
            } 
           }
   return nroSec_;
    }
/**
 * Devuelve el listadod e solicitudes del programa especificado o todas
 * @param pPrograma
 * @param pEstado
 * @return 
 */
public ArrayList <Solicitud > getSolicitudes(String pPrograma,String pEstado)
{
        conexion_= ConexionSolicitudes.getConexionSCCFesad();
     Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        ArrayList <Solicitud> lista_=new ArrayList<Solicitud>();
        String filtro="", filtro2="";
        Solicitud sol;
        if (!pPrograma.equals(""))
            filtro="  nombre_programa='" + pPrograma  + "' "; 
        if (!pEstado.equals(""))
            filtro2= "  estado_solicitud='" + pEstado + "' ";
        if (pPrograma.equals(""))
        { 
            if ( !pEstado.equals(""))
                filtro = "WHERE " + filtro2;
        }
        else
        {
            filtro = "WHERE " + filtro;
            if (! pEstado.equals(""))
                filtro=filtro + " AND "  + filtro2;
        }    
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
               query =  "SELECT  nombre_programa, usuario_atendio, codigo_asignatura, nombre_asignatura, " +
                       "id_solicitud, estado_solicitud, fecha_solicitud,fecha_atencion, restaurar, todos_los_grupos, fecha_notificacion, COUNT(*) AS grupos, "+
                       "id_curso_moodle FROM v_solicitudes_cg " + filtro +" GROUP BY nombre_programa, "+
                       "codigo_asignatura, id_solicitud ORDER BY id_solicitud ASC ";
    //        System.out.println(query);
            rset_=stmt_.executeQuery(query);
            Long ns;
            while (rset_.next())
            {
                ns=rset_.getLong("id_solicitud");
                sol = new Solicitud( ns.longValue(),
                        rset_.getString("nombre_programa") , rset_.getString("codigo_asignatura"),
                        rset_.getString("nombre_asignatura"),rset_.getString("estado_solicitud"),
                        rset_.getString("grupos"));
               sol.setFechaSolicitud(rset_.getString("fecha_solicitud"));
               sol.setUsuarioAtendio(rset_.getString("usuario_atendio"));
               sol.setRestaurar(rset_.getString("restaurar"));
               sol.setTodosLosGrupos(rset_.getString("todos_los_grupos"));
               if (rset_.getString("fecha_atencion")!=null)
               {
                   sol.setFechaAtendido(rset_.getString("fecha_atencion"));
                   sol.setIdMoodle(rset_.getString("id_curso_moodle"));
               }  
               if (rset_.getString("fecha_notificacion")!=null)
               {
                   sol.setFechaNotificacion(rset_.getString("fecha_notificacion"));
               }  
                lista_.add(sol);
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
 * Devuelve el listado de solicitudes totales por el  programa especificado o todas
 * @param pPrograma
 * @param pEstado
 * @return 
 */
public ArrayList <Solicitud > getTotalSolicitudes(String pPrograma,String pEstado)
{
    conexion_= ConexionSolicitudes.getConexionSCCFesad();
     Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        ArrayList <Solicitud> lista_=new ArrayList<Solicitud>();
        String filtro="", filtro2="";
        Solicitud sol;
 
        if (!pEstado.equals(""))
            filtro2= "  estado_solicitud='" + pEstado + "' ";
        if (pPrograma.equals(""))
        { 
            if ( !pEstado.equals(""))
                filtro = "WHERE " + filtro2;
        }
        else
        {
            filtro = "WHERE " + "nombre_programa='" + pPrograma  + "' ";
            if (! pEstado.equals(""))
                filtro=filtro + " AND "  + filtro2;
        }    
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
               query =  "SELECT nombre_programa, estado_solicitud, " +
                       "COUNT(estado_solicitud)as "
                       + "solicitudes FROM solicitudes " +
                       filtro + "GROUP BY nombre_programa, estado_solicitud ";
               query =  "SELECT nombre_programa, estado_solicitud, COUNT(*) AS solicitudes  FROM v_solicitudes_unicas "+
                       filtro + "GROUP BY nombre_programa, estado_solicitud ";
            System.out.println(query);
            rset_=stmt_.executeQuery(query);
            Long ns;
            while (rset_.next())
            {
                sol = new Solicitud( rset_.getString("nombre_programa") ,
                        rset_.getString("estado_solicitud"),
                        rset_.getString("solicitudes"));
                lista_.add(sol);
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
     *  Modifica el profesional especificado
     @param Profesional
     **/
/*    public void modificarProfesional(Profesional BProfesional_) 
   {
        Statement stmt_=null;
        int ins_ = 0;
        String query=null;
        Profesional prof_ = null;
        prof_=new Profesional();
        prof_=BProfesional_;
      try {
            stmt_=conexion_.createStatement();
              query = "UPDATE PERSONAS SET "+"NUMERO_IDENTIFICACION='"+prof_.getaNumeroIdentificacion()+"'," +
                  "NOMBRES_PERSONA='"+prof_.getaNombrePersona()+"',APELLIDOS_PERSONA='"+prof_.getaApellidoPersona()+
                  "',SEXO='"+prof_.getaSexo()+"', DIRECCION_PERSONA='"+prof_.getaDireccionPersona()+"'," +
                  "TELEFONO_DOMICILIO='"+prof_.getaTelefonoDomicilio()+"',TELEFONO_OFICINA='"+prof_.getaTelefonoOficina()+
                  "',TELEFONO_MOVIL='"+prof_.getaTelefonoMovil()+"', CODIGO_TIPO_DOCUMENTO='"+prof_.getaCodigoTipoDocumento()+
                  "', " + "CODIGO_EMPRESA_SALUD='"+prof_.getaCodigoEmpresa()+"',CODIGO_PROFESION='"+
                  prof_.getaCodigoProfesion()+"',CODIGO_TIPO_USUARIO='"+prof_.getaCodigoTipoUsuario()+
                  "',NUMERO_CARNET='"+prof_.getaNumeroCarnet()+"'," +
                  "TIPO_AFILIADO='"+prof_.getaTipoAfiliado()+"', " +
                  "MINUTOS_CITA='"+ prof_.getaMinutosCita() +"', " +
                  "ESTADO_PROFESIONAL_SISTEMA='"+ prof_.getaEstadoProfesionalSistema()+"' " +
                  "WHERE CODIGO_PERSONA='"+prof_.getaCodigoProfesional()+"'";
            //  System.out.println("query mod Prof=" + query);
            ins_=stmt_.executeUpdate(query);
        }
        catch (SQLException sql) {
            System.out.println("Error modificando  datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt_!=null) {
                try {
                    stmt_.close();
                }
                catch(SQLException sql) {
                    sql.getMessage();
                }
            }
        }
    }
*/
}

