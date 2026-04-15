/*
 * Conexion.java
 *
 * Created on 11 de diciembre de 2005, 11:31
 */

package DAO;
import java.sql.*;
//import java.sql.Connection;
//*import java.sql.DriverManager;
//import java.util.ArrayList;
//import org.apache.jasper.tagplugins.jstl.core.Catch;

public class ConexionSIRA {
    
  //  Connection conexion;    
  private static  String urlSSIRA= "jdbc:oracle:thin:@172.16.1.3:1521:BDSIRA";
  private static String usuario="elopez"; // scc";
  private static String clave="asiraEV1520";//"SCFesad14";
  private static Connection conexionOracle;
  private static Statement sentenciaOracle;
  private static String periodo="260";
  
  public static Connection getConexionOracle()
   {
    try
     {
        // Se carga el driver JDBC-ODBC
            Class.forName ("oracle.jdbc.driver.OracleDriver"); 
            // Se establece la conexion con la base de datos
            conexionOracle = DriverManager.getConnection (urlSSIRA, usuario, clave);
    //        sentenciaOracle = conexionOracle.createStatement();
            return conexionOracle;
     }
     catch (Exception e_)
     {
         System.out.println("Error al intentar la conexión: " + e_.getMessage());
         
     }
        return null;
   }
    //
   public static String getPeriodo()
   {
       return periodo;
   }
}