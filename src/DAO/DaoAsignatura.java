/*
 *muestra la información para realizar la solicitud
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
public class DaoAsignatura {
         Connection conexion_;
    /** Creates a new instance of DaoSede */
    public DaoAsignatura(Connection pConexion) {
         conexion_=pConexion;
        //conexion_=ConexionSolicitudes.getConexionSCCFesad();
    }
    /**
     * Devuelve el listado de Asignaturas, con numero grupos y estudiantes
     * @param pPrograma
     * @return 
     */
    public Vector getAsignaturasConEstudiantes(String pPrograma)
    {
         //conexion_= Conexion.getConexionSistema();
        conexion_=ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        Vector lista_=new Vector();
        String filtro="";
        Asignatura asig;
        if (!pPrograma.equals(""))
            filtro=" WHERE nombre_programa='" + pPrograma + "' ";
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query=" select nombre_programa, nro_asignatura, nombre_asignatura " +
                     " from " + // "count(*) as grupos ,  sum(estudiantes) as estudiantes from " +
                     "moodlepro " + filtro + " group by nombre_programa, nro_asignatura, "+
                     "nombre_asignatura ORDER BY nombre_asignatura";
            System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                asig = new Asignatura(rset_.getString("nombre_programa"),
                        rset_.getString("nro_asignatura"),rset_.getString("nombre_asignatura"),
                        "","");
                lista_.add(asig);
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
     * Devuelve el dato de la asignatura con número estudiantes
     * @param pPrograma
     * @return 
     */
    public Asignatura getInfoAsignaturaConNumEstudiantes(String pPrograma,
            String pNroAsignatura, String pGrupo)
    {
        conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        String filtro="";
        Asignatura asig=null;
        if (!pPrograma.equals(""))
            filtro=" WHERE nombre_programa='" + pPrograma + "' AND " +
                    "nro_asignatura= '" + pNroAsignatura + "' AND " +
                    "grupo='" + pGrupo + "'";
        try {
            stmt_=conexion_.createStatement();
             query= "SELECT nombre_programa, nro_asignatura, " +
                     "nombre_asignatura, grupo, estudiantes " +
                     "FROM " +
                     "v_asignaturas " + filtro + "";
         //    System.out.println("isql="+query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                asig = new Asignatura(rset_.getString("nombre_programa"),
                        rset_.getString("nro_asignatura"),rset_.getString("nombre_asignatura"),
                        rset_.getString("grupo"),rset_.getString("estudiantes"));
            }        
        }    catch (SQLException sql) {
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
        
        return  asig;
    }
    /**
     * Devuelve la asignación de docente al curso
     * @param pPrograma
     * @param pNroAsignatura
     * @param pGrupo
     * @return 
     */
    public Asignatura getInfoDocenteAsignatura(String pPrograma,
            String pNroAsignatura, String pGrupo)
    {
         conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        String filtro="";
        Asignatura asig=null;
        asig = this.getInfoAsignaturaConNumEstudiantes(pPrograma, 
                pNroAsignatura, 
                pGrupo);
         conexion_= ConexionSolicitudes.getConexionSCCFesad();
        if (!pPrograma.equals(""))
            filtro=" WHERE nombre_programa='" + pPrograma + "' AND " +
                    "nro_asignatura= '" + pNroAsignatura + "' AND " +
                    "grupo='" + pGrupo + "'";
        try {
            stmt_=conexion_.createStatement();
             query= "SELECT * " +
                     "FROM " +
                     "v_asignaturas " + filtro + "";
          //   System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {              
                asig = new Asignatura(rset_.getString("nro_iden_prof"),
                        rset_.getString("apellido_profesor") + " " + rset_.getString("nombre_profesor"),
                        rset_.getString("nombre_programa"),rset_.getString("nro_asignatura"),
                        rset_.getString("nombre_asignatura"),rset_.getString("grupo"),
                        rset_.getString("DIRECCION_MAIL_UPTC"),rset_.getString("nombre_sede"),
                        rset_.getString("nro_sede"),rset_.getString("estudiantes"));
         }        
        }    catch (SQLException sql) {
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
        
        return  asig;
    }
     /**
     * Devuelve el listado de Asignaturas, con numero grupos y estudiantes
     * @param pPrograma
     * @return 
     */
    public ArrayList getDetalleGrupos(String pPrograma, String pNroAsignatura)
    { conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        ArrayList  lista_=new ArrayList();
        String filtro="";
        Asignatura asig;
        if (!pPrograma.equals(""))
            filtro=" WHERE va.nombre_programa='" + pPrograma + "' AND "+
                    "va.nro_asignatura='" + pNroAsignatura + "' ORDER BY nombre_sede ";
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query=" select * from " +
                     "v_asignaturas " + filtro + "";
            query =  "SELECT   va.* ,   vs.id_solicitud, vs.estado_solicitud   FROM (v_asignaturas  va  " +
                        " LEFT JOIN v_solicitudes_cg vs " +
                     "ON ((va.grupo = vs.grupo_moodle) "+
                     "AND (va.nro_asignatura = vs.codigo_asignatura)" +
                     "AND (va.nombre_programa = vs.nombre_programa)" +
                    " AND (vs.estado_solicitud<>'N'))) " +
                    filtro + "";

/*             query =  "SELECT   `va`.* ,   `vs`.`id_solicitud`   FROM (`v_asignaturas`  `va`  " +
                        " LEFT JOIN `v_solicitudes_cg` `vs` " +
                     "ON ((`va`.`grupo` = `vs`.`grupo`) "+
                     "AND (`va`.`nro_asignatura` = `vs`.`codigo_asignatura`)" +
                     "AND (`va`.`nombre_programa` = `vs`.`nombre_programa`) " +
                     filtro = + "))";
  */          System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                asig = new Asignatura(rset_.getString("nro_iden_prof"),
                        rset_.getString("apellido_profesor") + " " + rset_.getString("nombre_profesor"),
                        rset_.getString("nombre_programa"),rset_.getString("nro_asignatura"),
                        rset_.getString("nombre_asignatura"),rset_.getString("grupo"),
                        rset_.getString("DIRECCION_MAIL_UPTC"),rset_.getString("nombre_sede"),
                        rset_.getString("nro_sede"),rset_.getString("estudiantes"),
                        rset_.getString("id_solicitud"));
                lista_.add(asig);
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
     * Devuelve el listado de Asignaturas, con numero grupos y estudiantes
     * @param pPrograma
     * @return 
     */
    public ArrayList getInfoGruposYSolicitudes(String pPrograma, String pNroAsignatura)
    {
         conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        ArrayList  lista_=new ArrayList();
        String filtro="";
        Asignatura asig;
        if (!pPrograma.equals(""))
            filtro=" WHERE mp.nombre_programa='" + pPrograma + "' AND "+
                    "mp.nro_asignatura='" + pNroAsignatura + "' ";
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query=" SELECT mp.*, scg.id_solicitud, scg.numero_estudiantes FROM moodlepro mp LEFT  JOIN " +
                     "v_solicitudes_cg scg ON mp.nombre_programa=scg.nombre_programa AND " + 
                     "mp.nro_asignatura=scg.codigo_asignatura AND scg.grupo=CONCAT(mp.nro_curso,'-',mp.nro_laboratorio) "+
                      filtro + "";
        //    System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
                asig = new Asignatura(rset_.getString("nro_iden_prof"),
                        rset_.getString("apellido_profesor") + " " + rset_.getString("nombre_profesor"),
                        rset_.getString("nombre_programa"),rset_.getString("nro_asignatura"),
                        rset_.getString("nombre_asignatura"),rset_.getString("grupo"),
                        rset_.getString("DIRECCION_MAIL_UPTC"),rset_.getString("nombre_sede"),
                        rset_.getString("nro_sede"),rset_.getString("estudiantes"));
                lista_.add(asig);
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
     * Devuelve el listado de Asignaturas, con numero grupos y estudiantes
     * @param pPrograma
     * @return 
     */
    public String  getNombreAsignatura(String pPrograma, String pNroAsignatura)
    {
         conexion_= ConexionSolicitudes.getConexionSCCFesad();
        Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        String filtro="";
        String nombreAsig_="";
        if (!pPrograma.equals(""))
            filtro=" WHERE nombre_programa='" + pPrograma + "' AND "+
                    "nro_asignatura='" + pNroAsignatura + "' ";
        try {
            stmt_=conexion_.createStatement();
             query=" select * from " +
                     "moodlepro " + filtro + " limit 1";
         //   System.out.println(query);
            rset_=stmt_.executeQuery(query);
            while (rset_.next())
            {
               nombreAsig_=  rset_.getString("nombre_asignatura");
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
        
        return  nombreAsig_;
    }       
      /**
    *  De la lista de usuarios, retorna el especificado
    **/
   public Usuario getProgramas(String pCodPro)
  {
      conexion_= ConexionSolicitudes.getConexionSCCFesad();
      Statement stmt_=null;
        ResultSet rset_ = null;
        String query=null;
        Usuario us_ = null;
        
        try {
            stmt_=conexion_.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
             query="SELECT username, nombre_persona, clave_usuario, rol_usuario from usuarios where  username='" + 
                        pCodPro +"'";
   //         System.out.println(query);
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
