package DAO;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
import java.sql.*;
import java.util.ArrayList;
import Modelo.Asignatura;
import Modelo.Utilidades;

/**
 *
 * @author elopez
 */
public class DaoMigracion {

    private static String periodo = ConexionSIRA.getPeriodo();

    public static void main(String args[]) {
        DaoMigracion.migrarActividadAcademica();
        DaoMigracion.migrarNumEstudiantes();
    }

    public static void migracionCompleta() {
        DaoMigracion.migrarActividadAcademica();
        DaoMigracion.migrarNumEstudiantes();
    }

    public static void migrarActividadAcademica() {
        Connection conexionOracle;
        Statement sentenciaOracle;
        ResultSet resultadoOracle;
        ArrayList<Asignatura> listaAsig_ = new ArrayList<Asignatura>();
        Asignatura temp_;
        Connection conexioMySQL = null;
        // Vaiable para crear la conexion a la DB        
        Statement SentenciasMySQL2 = null;

        String driver = "com.mysql.jdbc.Driver";
        /*procedimiento de la conexion*/
        int j = 0;
        String query_ = "";

        String nro_ced = "";
        String ape_doc = null, nomb_doc = null, nomb_asig = null, nomb_prog = null, email = null,
                nomb_sede = null, nomb_fac = null, nro_asig = null, nro_curso = null, nro_lab = null,
                nro_prog = null, nro_sede = null, nro_fac = null;
        ConexionSolicitudes conexion = new ConexionSolicitudes();
        conexioMySQL = conexion.getConexionSCCFesad();
        try {
            // Se carga el driver JDBC-ODBC
            Class.forName("oracle.jdbc.driver.OracleDriver");
            // Se establece la conexion con la base de datos
            conexionOracle = ConexionSIRA.getConexionOracle();
            sentenciaOracle = conexionOracle.createStatement();
            //     System.out.println( "Seleccionando..." );
            String sql = "select NRO_IDEN_PROF, APELLIDO_PROFESOR, NOMBRE_PROFESOR, NRO_ASIGNATURA, NOMBRE_ASIGNATURA, NRO_CURSO, NRO_LABORATORIO, NRO_PROGRAMA, replace(replace(NOMBRE_PROGRAMA, 'Ó', 'O'), 'Á', 'A') NOMBRE_PROGRAMA, DIRECCION_MAIL_UPTC, NOMBRE_SEDE, NRO_SEDE, NOMBRE_FACULTAD, NRO_FACULTAD"
                    + "  from moodlepro where (NOMBRE_FACULTAD like '%DISTANCIA%' OR NOMBRE_PROGRAMA like '%BASICA%' OR NOMBRE_PROGRAMA like '%PRIMARIA%')"
                    + "  AND NRO_PERIODO=" + periodo + " ";
            System.out.println(sql); //203 s12015 //199 s2 2014 // 193  s2 2013 // 197 s1 2014
            resultadoOracle = sentenciaOracle.executeQuery(sql);
            //     Asignatura temp_;
            System.out.println("Iniciando migracion " + Utilidades.getFechaHoraActual());
            while (resultadoOracle.next()) {
                nro_ced = resultadoOracle.getString("NRO_IDEN_PROF");
                ape_doc = resultadoOracle.getString("APELLIDO_PROFESOR");
                nomb_doc = resultadoOracle.getString("NOMBRE_PROFESOR");
                nro_asig = resultadoOracle.getString("NRO_ASIGNATURA");
                nomb_asig = resultadoOracle.getString("NOMBRE_ASIGNATURA");
                nro_curso = resultadoOracle.getString("NRO_CURSO");
                nro_lab = resultadoOracle.getString("NRO_LABORATORIO");
                nro_prog = resultadoOracle.getString("NRO_PROGRAMA");
                nomb_prog = resultadoOracle.getString("NOMBRE_PROGRAMA");
                email = resultadoOracle.getString("DIRECCION_MAIL_UPTC");
                nomb_sede = resultadoOracle.getString("NOMBRE_SEDE");
                nro_sede = resultadoOracle.getString("NRO_SEDE");
                nomb_fac = resultadoOracle.getString("NOMBRE_FACULTAD");
                nro_fac = resultadoOracle.getString("NRO_FACULTAD");

                ape_doc = ape_doc.replaceAll("'", ".");
                nomb_doc = nomb_doc.replaceAll("'", ".");

                temp_ = new Asignatura(nro_ced, ape_doc, nomb_doc, nomb_prog, nro_prog, nro_asig, nomb_asig,
                        email, nomb_sede, nro_sede,
                        nomb_fac, nro_fac, nro_curso, nro_lab);
                temp_.setNombreFacultad(nomb_fac);
                listaAsig_.add(temp_);
            }
            System.out.println("total registros " + listaAsig_.size() + "-" + Utilidades.getFechaHoraActual());
            resultadoOracle.close();            

            // Crea la conexion a la DB
            SentenciasMySQL2 = conexioMySQL.createStatement();

            SentenciasMySQL2.executeUpdate("DELETE FROM moodlepro");
            for (j = 0; j < listaAsig_.size(); j++) {
                temp_ = listaAsig_.get(j);

                query_ = "INSERT INTO `moodlepro`"
                        + "(`id`,`nro_iden_prof`,`apellido_profesor`,`nombre_profesor`,`nro_asignatura`,`nombre_asignatura`,"
                        + "`nro_curso`,`nro_laboratorio`,`nro_programa`,`nombre_programa`,`direccion_mail_uptc`,`nombre_sede`,`nro_sede`,`"
                        + "nombre_facultad`,`nro_facultad`,`grupo`) "
                        + "VALUES ('" + (j + 1) + "','" + temp_.getNroIdenProf() + "','" + temp_.getApellidoProfesor()
                        + "','" + temp_.getNombreProfesor() + "',' " + temp_.getNroAsignatura()
                        + "','" + temp_.getNombreAsignatura() + "','" + temp_.getNroCurso()
                        + "','" + temp_.getNroLaboratorio() + "','" + temp_.getNroPrograma()
                        + "','" + temp_.getNombrePrograma() + " ',' " + temp_.geteMail()
                        + "','" + temp_.getNombreSede() + "','" + temp_.getNroSede()
                        + "','" + temp_.getNombreFacultad() + "','" + temp_.getNroFacultad()
                        + "','" + temp_.getNroCurso() + "-" + temp_.getNroLaboratorio() + "');";
                
                SentenciasMySQL2.executeUpdate(query_);
//       }  }
            }
            query_ = "UPDATE `parametros` SET `registros_actualizados_prof`='"
                    + j + "' , `fecha_actualizacion_moodlepro`='" + Utilidades.getFechaHoraActual() + "' "
                    + "WHERE `id_parametros`='1';";
            //          System.out.println(query_);
            SentenciasMySQL2.executeUpdate(query_);
        } catch (Exception exc) {
            System.out.println(exc.getMessage() + "\n" + query_);
            exc.printStackTrace();
        }
        conexion.cerrarConexion(conexioMySQL);
        System.out.println("Registros migrados " + j + " ' " + Utilidades.getFechaHoraActual());
//            insertResultadosMYSQL =

    }

    public static void migrarNumEstudiantes() {
        Connection conexionOracle;
        Statement sentenciaOracle;
        ResultSet resultadoOracle;
        ArrayList<Asignatura> listaAsig_ = new ArrayList<Asignatura>();
        Asignatura temp_;
        Connection conexioMySQL = null;
        // Vaiable para crear la conexion a la DB
        //  Statement SentenciasMySQL = null;
        Statement SentenciasMySQL2 = null;
        // Variable para realizar la consulta la tabla docente de la DB
        //   ResultSet reinicioResultadosMYSQL = null;
        //   ResultSet insertResultadosMYSQL = null;
        /*parametros para la conexion*/
 
         /*procedimiento de la conexion*/
        int j = 0;
        String query_ = "";
        // reseteo de la tabla moodlepro        
        String nro_ced = "";
        String ape_doc = null, nomb_doc = null, nomb_asig = null, nomb_prog = null, email = null,
                nomb_sede = null, nomb_fac = null, nro_asig = null, nro_curso = null, nro_lab = null,
                nro_prog = null, nro_sede = null, nro_fac = null;
        try {
            // Se carga el driver JDBC-ODBC
            //Class.forName ("oracle.jdbc.driver.OracleDriver"); 
            // Se establece la conexion con la base de datos
            conexionOracle = ConexionSIRA.getConexionOracle();
            sentenciaOracle = conexionOracle.createStatement();
            
            query_ = "SELECT  replace(replace(nombre_programa, 'Ó', 'O'), 'Á', 'A') nombre_programa, nombre_asignatura, nro_asignatura, nombre_sede, "
                    + "grupo,COUNT(grupo) AS estudiantes FROM moodlees "
                    + "WHERE (NOMBRE_FACULTAD LIKE '%DISTANCIA%' OR NOMBRE_PROGRAMA LIKE '%BASICA%' OR NOMBRE_PROGRAMA like '%PRIMARIA%' OR NOMBRE_PROGRAMA LIKE '%EN GESTION DE INTEGRIDAD%' OR NOMBRE_PROGRAMA LIKE '%INSTITUTO INTERNACIONAL DE IDIOMAS%')  AND NRO_PERIODO= " + periodo
                    + " GROUP BY nombre_programa, nombre_asignatura, nombre_sede,nro_asignatura, grupo ";
            System.out.println("migrar estudiantes: " + query_);
            resultadoOracle = sentenciaOracle.executeQuery(query_);

            //     Asignatura temp_;
            while (resultadoOracle.next()) {
                nomb_prog = resultadoOracle.getString("NOMBRE_PROGRAMA");
                nomb_asig = resultadoOracle.getString("NOMBRE_ASIGNATURA");
                nro_asig = resultadoOracle.getString("NRO_ASIGNATURA");
                nomb_sede = resultadoOracle.getString("NOMBRE_SEDE");
                nro_curso = resultadoOracle.getString("GRUPO");
                nro_lab = resultadoOracle.getString("ESTUDIANTES");

                temp_ = new Asignatura(nomb_prog, nro_asig, nomb_asig, nomb_sede,
                        nro_curso, nro_lab);
                listaAsig_.add(temp_);
            }
            System.out.println("inicia total registros de información estudiantes: " + listaAsig_.size() + " - " + Utilidades.getFechaHoraActual());
            resultadoOracle.close();
            //   Class.forName(driver);
            ConexionSolicitudes conexion = new ConexionSolicitudes();
            conexioMySQL = conexion.getConexionSCCFesad();//DriverManager.getConnection(url,usuario,clave);
            // Crea la conexion a la DB
            SentenciasMySQL2 = conexioMySQL.createStatement();

            SentenciasMySQL2.executeUpdate("DELETE FROM moodlees");
            for (j = 0; j < listaAsig_.size(); j++) {
                temp_ = listaAsig_.get(j);

                query_ = "INSERT INTO `moodlees`"
                        + "(`id`,`nombre_programa`,`nombre_asignatura`,`nro_asignatura`,`nombre_sede`,"
                        + "`grupo`,`estudiantes`) "
                        + "VALUES ('" + (j + 1) + "','" + temp_.getNombrePrograma() + "','" + temp_.getNombreAsignatura()
                        + "','" + temp_.getNroAsignatura() + "',' " + temp_.getNombreSede()
                        + "','" + temp_.getGrupo()
                        + "','" + temp_.getNumEstudiantes() + "');";
                
                SentenciasMySQL2.executeUpdate(query_);

            }
            System.out.println("finalizó  estudiantes: " + j + " - " + Utilidades.getFechaHoraActual());
            query_ = "UPDATE `parametros` SET `registros_actualizados_estudiantes`='"
                    + j + "' , `fecha_actualizacion_moodlees`='" + Utilidades.getFechaHoraActual() + "' "
                    + "WHERE `id_parametros`='1';";
            
            SentenciasMySQL2.executeUpdate(query_);
            conexioMySQL.close();
        } catch (Exception exc) {
            System.out.println(exc.getMessage() + "\n" + query_);

        }
        System.out.println("Registros migrados de informacion estudiants:" + j);


    }
}
