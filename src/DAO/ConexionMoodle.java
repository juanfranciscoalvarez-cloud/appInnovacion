/*
 * Conexion.java
 *
 * Created on 11 de diciembre de 2005, 11:31
 */
package DAO;

import Modelo.CursoMoodle;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class ConexionMoodle {

    //  Connection conexion;    
    private static ArrayList<Connection> conexiones = new ArrayList<Connection>();
    private final String urlMoodle = "jdbc:mysql://172.16.0.225:3306/multimodalidad_2026_s1?useSSL=false&allowPublicKeyRetrieval=true&characterEncoding=utf8";
    private final String usuario = "umultimodalidad";
    private final String clave = "Dbmult1P4ssDB";
    
    public ArrayList<Connection> getConexiones() {
        return conexiones;
    }

    // Creates a new instance of conexion */
    public ConexionMoodle() {
        
    }

    private Connection getNuevaConexion() {
        Connection conexion = null;
        try {

            //      mostrarConexiones("antes de crear una nueva conexión");
            //lCargar el driver
            
            Class.forName("com.mysql.jdbc.Driver");
            conexion = (Connection) DriverManager.getConnection(urlMoodle, usuario, clave);
            System.out.println("CONECTANDOSE A  ---> " + urlMoodle);
            getConexiones().add(conexion);
        } catch (Exception e) {            
            System.out.println("Error en la conexion " + urlMoodle + e.getMessage());
        }
        return conexion;
    }

    public Connection getConexionMoodle() {
        Connection con_ = null;
        boolean ingreso = true;
        
        if (getConexiones().size() < 1) {
            con_ = this.getNuevaConexion();
            getConexiones().add(con_);
        
        } else if (getConexiones().size() > 50) {
            System.out.println("hay muchas conexiones abiertas de moodle a la base de datos!!" + this.getConexiones().size());
            con_ = getConexiones().get(0);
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

        return con_;

    }

    public void cerrarConexion(Connection pConexion) {
        try {
            this.getConexiones().remove(pConexion);
            pConexion.close();
            //mostrarConexiones();
            for (int i = 0; i < getConexiones().size(); i++) {
                if (getConexiones().get(i).isClosed()) {
                    getConexiones().remove(i);
                }
            }
        } catch (Exception e) {
            System.err.print("Hubo un error al cerrar la conexion a moodle " + e.getMessage());
        }

        this.mostrarConexiones("--luego de cerrar moodle ");
    }

    public void mostrarConexiones(String texto) {        
        System.out.println(texto);
        System.out.println("*** Conexiones moodle " + this.getConexiones().size());
    }
}
