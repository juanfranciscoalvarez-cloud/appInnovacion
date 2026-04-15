/*
 * Conexion.java
 *
 * Created on 11 de diciembre de 2005, 11:31
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class ConexionSolicitudes {

    //private static String urlMySQL = "jdbc:mysql://172.16.0.175:3306/solcursos_fesad_2025_s2?characterEncoding=utf8";
    private static String urlMySQL = "jdbc:mysql://172.16.0.175:3306/solcursos_fesad_2026_s1?characterEncoding=utf8";
    private static String username = "alfredo";
    private static String clave = "Alopez.2021";
    //Connection conexion;   
    private static ArrayList<Connection> conexiones = new ArrayList<Connection>();

    /**
     * @return the conexiones
     *
     * public static void main(String[] arg){ ConexionSolicitudes co = new
     * ConexionSolicitudes(); co.getConexion();
    }
     */
    public static ArrayList<Connection> getConexiones() {
        return conexiones;
    }

    /**
     * @param aConexiones the conexiones to set
     */
    public static void setConexiones(ArrayList<Connection> aConexiones) {
        conexiones = aConexiones;
    }

    /**
     * Creates a new instance of conexion
     */
    public ConexionSolicitudes() {
        
    }

    private Connection getConexion() {
        Connection conexion = null;
        try {

            //lCargar el driver
            String driverName = "com.mysql.jdbc.Driver";
            Class.forName(driverName);            
            conexion = DriverManager.getConnection(urlMySQL, username, clave); //"local","appsvirtual10");
            System.out.println("CONECTANDOSE A  ---> " + urlMySQL);
            if (getConexiones().size() < 1) {
                getConexiones().add(conexion);
            }
        } catch (Exception e) {
            //e.printStackTrace();
            System.out.println("Error en la conexion " + e.getMessage());
        }
        return conexion;
    }

    public static Connection getConexionSCCFesad() {
        Connection con_ = null;
        boolean ingreso = true;
        ConexionSolicitudes conex_ = new ConexionSolicitudes();
        //  mostrarConexiones("--- antes");        
        //si no hay conexiones la crea
        if (ConexionSolicitudes.getConexiones().size() < 1)//<51)
        {
            con_ = conex_.getConexion();
            ConexionSolicitudes.getConexiones().add(con_);
           
        } else {
           
            //si ya hay, devuelve la primera 
            ingreso = false;
            con_ = ConexionSolicitudes.getConexiones().get(0);
          
        }
        
        //con_=this.getConexion();
        try {
            if (con_.isClosed()) {
                con_ = conex_.getConexion();
            }
        } catch (Exception ex_) {
            System.out.println("Error conexion al intentar crearla por estar cerrada");
        }
        //   mostrarConexiones("--- Despues");
        return con_;

    }

    public void cerrarConexion(Connection pConexion) {
        if (1 == 1) {
            return;//modificado por error en conexiones feb14
        }
        try {
            //     mostrarConexiones("antes ");
            //          System.out.println("conexiones activas antes de remover: " + (getConexiones().size()));
            pConexion.close();
            this.getConexiones().remove(pConexion);

            //    pConexion.dispose();
            //       System.out.println("conexiones activas luego de cerrar : " + (getConexiones().size()));
            //total   mostrarConexiones("despues ");
            /*    for (int i=0;i<getConexiones().size();i++)
            {   
             if (getConexiones().get(i).isClosed())
                 getConexiones().remove(i);
             System.out.print("conexiones luego de eliminar");// " +i + ":" + getConexiones().get(i).toString()+ "\n");
             this.mostrarConexiones();
       
       }    */
            //       System.out.println("conexiones activas luego de depurar: " + (getConexiones().size()));
        } catch (Exception e) {
            System.err.print("Hubo un error al cerrar la conexion " + e.getMessage());
        }

    }

    public static void mostrarConexiones(String texto) {
        System.out.print("******** " + texto);
        for (int i = 0; i < ConexionSolicitudes.getConexiones().size(); i++) {
            System.out.print("con " + i + ":" + ConexionSolicitudes.getConexiones().get(i).toString() + "\n");
        }
        //     System.out.println("Conexiones sistemaF: "  + this.getConexiones().size());
    }

}
