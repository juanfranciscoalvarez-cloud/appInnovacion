package DAO;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
import java.sql.*;
import java.util.ArrayList;
import Modelo.EstudianteSIRA;

/**
 *
 * @author elopez
 */
public class DaoEstudianteSIRA {

    /**
     * Devuelve la información del estudiante especificando el código o el
     * documento
     *
     * @param pEstudiante 
     * @param filtro 
     * @author Juan Alvarez / Miguel Cortez / Alfredo Lopez
     * @return
     */
    public ArrayList<EstudianteSIRA> getAsignaturasEstudianteSIRA(String pEstudiante, int filtro) //Alfredo: agrega parametro String pemail
    {
        Connection conexionOracle;
        Statement sentenciaOracle;
        ResultSet resultadoOracle;
        ArrayList<EstudianteSIRA> listaAsig_ = new ArrayList<EstudianteSIRA>();
        EstudianteSIRA temp_;
        
        /*parametros para la conexion*/
        int j = 0;
        String query_ = "";
        // reseteo de la tabla moodlepro
        //reinicioResultadosMYSQL = SentenciasMySQL.executeQuery("TRUNCATE TABLE `sc_fesad_s2_2011`.`moodlepro`");
        //resultadosMYSQL = SentenciasMySQL.executeQuery("select * from carga_moodlepro_doc");
        String nro_ced = "";
        String filtro_ = " WHERE ";
        String apellidoEstudiante = null, nombreEstudiante = null, nomb_asig = null, nomb_prog = null, email = null,
                nomb_sede = null, nomb_fac = null, nro_asig = null, grupo = null, codigoEstudiante = null, numeroPeriodo = null, estado = null; //Agrega Alfredo estado=null
 
        
        /**
         * Organiza el query según el tipo de filtro:
         * 1- Código estudiante
         * 2- Correo estudiante
         * 3- Número de documento
         */
        switch(filtro){
            case 1:
                filtro_ += " NRO_ESTUDIANTE=" + pEstudiante;
                break;
            case 2:
                filtro_ += " DIRECCION_MAIL_UPTC='" + pEstudiante + "@uptc.edu.co'";  //Agrega Alfredo
                break;
            case 3:
                filtro_ +=" NRO_IDEN_EST='" + pEstudiante + "'";
                break;
            default:
                break;
        }
                       
        try {
            // Se carga el driver JDBC-ODBC
            Class.forName("oracle.jdbc.driver.OracleDriver");
            // Se establece la conexion con la base de datos
            conexionOracle = ConexionSIRA.getConexionOracle();
            sentenciaOracle = conexionOracle.createStatement();
            //         System.out.println( "Seleccionando..." );
            query_ = "select * from moodlees  " + filtro_;
            resultadoOracle = sentenciaOracle.executeQuery(query_);
            System.out.println("sql==" + query_);
            //     Asignatura temp_;
            while (resultadoOracle.next()) {
                nro_ced = resultadoOracle.getString("NRO_IDEN_EST");
                apellidoEstudiante = resultadoOracle.getString("APELLIDO_ESTUDIANTE");
                nombreEstudiante = resultadoOracle.getString("NOMBRE_ESTUDIANTE");
                nro_asig = resultadoOracle.getString("NRO_ASIGNATURA");
                nomb_asig = resultadoOracle.getString("NOMBRE_ASIGNATURA");
                grupo = resultadoOracle.getString("GRUPO");
                nomb_prog = resultadoOracle.getString("NOMBRE_PROGRAMA");
                email = resultadoOracle.getString("DIRECCION_MAIL_UPTC");
                nomb_sede = resultadoOracle.getString("NOMBRE_SEDE");
                nomb_fac = resultadoOracle.getString("NOMBRE_FACULTAD");
                codigoEstudiante = resultadoOracle.getString("NRO_ESTUDIANTE");
                estado = resultadoOracle.getString("NOMBRE_ESTADO");  //Agrega Alfredo
                if (resultadoOracle.getString("NRO_PERIODO") == null) {
                    numeroPeriodo = "0";
                } else {
                    numeroPeriodo = resultadoOracle.getString("NRO_PERIODO");
                }
                temp_ = new EstudianteSIRA(codigoEstudiante, nro_ced, apellidoEstudiante, nombreEstudiante, nomb_prog, nro_asig, nomb_asig,
                        grupo, email, nomb_sede, nomb_fac, numeroPeriodo, estado); //Agrega Alfredo estado
                listaAsig_.add(temp_);
            }
            //  System.out.println("total asignaturas " + listaAsig_.size());
            resultadoOracle.close();
            conexionOracle.close();
        } catch (Exception exc) {
            System.out.println(exc.getMessage() + "\n" + query_);
            exc.printStackTrace();
        }
        return listaAsig_;
    }

    /**
     * Devuelve erl número de estudiantes de la asignatura y periodo indicado
     *
     * @param pCodigoAsignatura
     * @param pGrupo
     * @param pPeriodo
     * @return
     */
    public long getEstudiantesAsignatura(String pCodigoAsignatura, String pGrupo, String pPeriodo) {
        Connection conexionOracle;
        Statement sentenciaOracle;
        ResultSet resultadoOracle;
        long estudiantes = 0;
        int j = 0;
        String query_ = "";
        String filtro_ = " ";
        if (!filtro_.equals("")) {
            filtro_ = " AND NRO_PERIODO=" + pPeriodo;
        }
        filtro_ = " WHERE NRO_ASIGNATURA=" + pCodigoAsignatura
                + " AND GRUPO='" + pGrupo + "' " + filtro_
                + "GROUP BY NOMBRE_ASIGNATURA ";
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conexionOracle = ConexionSIRA.getConexionOracle();
            sentenciaOracle = conexionOracle.createStatement();
            query_ = "SELECT nombre_asignatura, count(*) AS estudiantes FROM moodlees  " + filtro_;
            resultadoOracle = sentenciaOracle.executeQuery(query_);
            System.out.println(" DaoProfesorSIRA sql==" + query_);

            while (resultadoOracle.next()) {
                estudiantes = resultadoOracle.getLong("estudiantes");
            }
            resultadoOracle.close();
            conexionOracle.close();
        } catch (Exception exc) {
            System.out.println(exc.getMessage() + "\n" + query_);
            //       exc.printStackTrace();
        }

        return estudiantes;
    }
}
