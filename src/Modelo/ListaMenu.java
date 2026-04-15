/*
 * ListaMenu.java
 *
 * Created on 15 de febrero de 2006, 10:23 AM
 *
 * Clase que modela una lista de una opción del menú principal.
 */

package Modelo;
import java.util.Vector;
import java.io.Serializable;
/**
 *
 * @author Administrador
 */
public class ListaMenu implements Serializable {
    
    /** Creates a new instance of ListaMenu */
    public ListaMenu(String pEncabezado, Vector pOpciones) {
        this.setAEncabezadoMenu( pEncabezado );
        this.setAOpciones( pOpciones );
    }

    /**
     * Holds value of property aEncabezadoMenu.
     */
    private String aEncabezadoMenu="";

    /**
     * Getter for property aEncabezadoMenu.
     * @return Value of property aEncabezadoMenu.
     */
    public String getAEncabezadoMenu() {

        return this.aEncabezadoMenu;
    }

    /**
     * Setter for property aEncabezadoMenu.
     * @param aEncabezadoMenu New value of property aEncabezadoMenu.
     */
    public void setAEncabezadoMenu(String aEncabezadoMenu) {

        this.aEncabezadoMenu = aEncabezadoMenu;
    }

    /**
     * Holds value of property aOpciones.
     */
    private Vector aOpciones=new Vector();

    /**
     * Getter for property aOpciones.
     * @return Value of property aOpciones.
     */
    public Vector getAOpciones() {

        return this.aOpciones;
    }

    /**
     * Setter for property aOpciones.
     * @param aOpciones New value of property aOpciones.
     */
    public void setAOpciones(Vector aOpciones) {

        this.aOpciones = aOpciones;
    }
    
}
