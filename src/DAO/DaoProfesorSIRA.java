package DAO;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
import java.sql.*;
import java.util.ArrayList;
import Modelo.Asignatura;
import Modelo.ProfesorSIRA;
import Modelo.Utilidades;
/**
 *
 * @author elopez
 */
public class DaoProfesorSIRA {
    
    /**
     * Devuelve la información del estudiante especificando el código o el documento
     * @param pNumeroDocumentoDocente
     * @param patipo
     * @return 
     */
    public   ArrayList <ProfesorSIRA>  getAsignaturasProfesorSIRA(String pNumeroDocumentoDocente, int tipo)
    {      
         Connection conexionOracle;
        Statement sentenciaOracle;
        ResultSet resultadoOracle;
        ArrayList <ProfesorSIRA> listaAsig_=new ArrayList<ProfesorSIRA>();
        ProfesorSIRA temp_;

        int j=0;
        String query_="";
        String nro_ced="";
        String estudiantes="";
        String filtro_="";
        if ( tipo==1)
             filtro_+=   " WHERE NRO_IDEN_PROF=" + pNumeroDocumentoDocente;
        else if (tipo==2)
        {
             filtro_+=   " WHERE DIRECCION_MAIL_UPTC = '" + pNumeroDocumentoDocente + 
                     "@uptc.edu.co'";
        }
        String apellidoProfesor=null, nombreProfesor=null, nomb_asig=null, nomb_prog=null, email=null, 
                nomb_sede=null, nomb_fac=null, nro_asig=null, grupo=null, codigoProfesor=null, numeroPeriodo=null;
   
        try
     {
           // Class.forName ("oracle.jdbc.driver.OracleDriver"); 
            conexionOracle = ConexionSIRA.getConexionOracle();
            sentenciaOracle = conexionOracle.createStatement();
            query_ = "select * from moodlepro  " +   filtro_;
            resultadoOracle=sentenciaOracle.executeQuery(query_);
      System.out.println(" DaoProfesorSIRA sql=="  + query_);
   //     Asignatura temp_;
        while (resultadoOracle.next())
            {
            nro_ced= resultadoOracle.getString("NRO_IDEN_PROF");
            apellidoProfesor = resultadoOracle.getString("APELLIDO_PROFESOR");
            nombreProfesor = resultadoOracle.getString("NOMBRE_PROFESOR");
            nro_asig = resultadoOracle.getString("NRO_ASIGNATURA");
            nomb_asig = resultadoOracle.getString("NOMBRE_ASIGNATURA");
            grupo = resultadoOracle.getString("NRO_CURSO") + "-" + resultadoOracle.getString("NRO_LABORATORIO");
            nomb_prog = resultadoOracle.getString("NOMBRE_PROGRAMA");
            email = resultadoOracle.getString("DIRECCION_MAIL_UPTC");
            nomb_sede = resultadoOracle.getString("NOMBRE_SEDE");
            nomb_fac = resultadoOracle.getString("NOMBRE_FACULTAD");
       
            if (resultadoOracle.getString("NRO_PERIODO")==null )
            {
                 numeroPeriodo="0";
            }
             else
            {
                 numeroPeriodo =resultadoOracle.getString("NRO_PERIODO");
            }
            
            temp_= new ProfesorSIRA( nro_ced, apellidoProfesor,nombreProfesor, nomb_prog,nro_asig, nomb_asig,
                    grupo, estudiantes, email, nomb_sede, nomb_fac, numeroPeriodo);
            listaAsig_.add(temp_);
            }
      //  System.out.println("total asignaturas " + listaAsig_.size());
            resultadoOracle.close();
           }catch(Exception exc)
            {
                System.out.println(exc.getMessage() + "\n" + query_);
       //         exc.printStackTrace();
            }
            return listaAsig_;
    
     }
}
