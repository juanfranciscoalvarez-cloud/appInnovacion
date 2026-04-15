/*
 * Conexion.java
 *
 * Created on 11 de diciembre de 2005, 11:31
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class ConexionMoodleOriginal {

    //  Connection conexion;    
    private static ArrayList<Connection> conexiones = new ArrayList<Connection>();
    private String urlMoodle = "jdbc:mysql://172.16.1.188:3306/moodle_distancia_2018_s2";
    private String usuario = "moodle_user";
    private String clave = "Moodl3_Us3r";

    public ArrayList<Connection> getConexiones() {
        return conexiones;
    }

    // Creates a new instance of conexion */
    public ConexionMoodleOriginal() {
        // System.out.println("en conexion en el constructor");
        //  this.Conectar();
    }

    private Connection getNuevaConexion() {
        Connection conexion = null;
        try {

            //      mostrarConexiones("antes de crear una nueva conexión");
            //lCargar el driver
            String driverName = "com.mysql.jdbc.Driver";
            Class.forName(driverName);
            //    System.out.println("Ya se cargo el driver");
            //  String url =
            conexion = DriverManager.getConnection(urlMoodle, usuario, clave);
            //   System.out.println("CONECTANDOSE A  ---> "+ url);
            getConexiones().add(conexion);
        } catch (Exception e) {
            //e.printStackTrace();
            System.out.println("Error en la conexion " + e.getMessage());
        }
        return conexion;
    }

    public Connection getConexionMoodle() {
        Connection con_ = null;
        boolean ingreso = true;
        // System.out.println("la conexion es:"+conexion+" en la conexion");    
        //  this.mostrarConexiones("--para traer una conexion");
        if (getConexiones().size() < 1) {
            con_ = this.getNuevaConexion();
            getConexiones().add(con_);
            //          System.out.println("conexiones activas " +( getConexiones().size()));
            //  mostrarConexiones();
            // return null;
        } else if (getConexiones().size() > 50) {
            System.out.println("hay muchas conexiones abiertas de moodle a la base de datos!!" + this.getConexiones().size());
            //    ingreso=false;
            con_ = getConexiones().get(0);
            //return this.conexion;
        } else {
            con_ = this.getNuevaConexion();
            getConexiones().add(con_);
        }
        try {
            if (con_ == null || con_.isClosed()) {
                con_ = this.getNuevaConexion();
            }
        } catch (Exception e_) {
            System.out.println("Error al intentar abrir la conexión cerrada");
            con_ = this.getNuevaConexion();
        }
        //         System.out.println("conexiones  moodle: " + this.getConexiones().size()+ ", se creo una nueva: " +ingreso);

        return con_;

    }

    public void cerrarConexion(Connection pConexion) {
        try {
            //          System.out.println("conexiones activas antes de remover: " + (getConexiones().size()));
            this.getConexiones().remove(pConexion);
            pConexion.close();
            //    pConexion.dispose();
            //       System.out.println("conexiones activas luego de cerrar : " + (getConexiones().size()));
            //mostrarConexiones();
            for (int i = 0; i < getConexiones().size(); i++) {
                if (getConexiones().get(i).isClosed()) {
                    getConexiones().remove(i);
                }
                //System.out.print("con " +i + ":" + getConexiones().get(i).toString()+ "\n");
            }
            //       System.out.println("conexiones activas luego de depurar: " + (getConexiones().size()));
        } catch (Exception e) {
            System.err.print("Hubo un error al cerrar la conexion a moodle " + e.getMessage());
        }

        // System.out.println("conexiones moodle ");
        this.mostrarConexiones("--luego de cerrar moodle ");
    }

    public void mostrarConexiones(String texto) {
        /*  for (int i=0;i<getConexiones().size();i++)
         {    
             System.out.print("con " +i + ":" + getConexiones().get(i).toString()+ "\n");
         }    
         */
        System.out.println(texto);
        System.out.println("*** Conexiones moodle " + this.getConexiones().size());
    }
}
