/*
 * OpcionMenu.java
 *
 * Created on 15 de febrero de 2006, 10:09 AM
 *
 * Representa una opción del menú del sistema.
 */

package Modelo;

import java.io.Serializable;
import java.io.IOException;

/**
 *
 * @author Administrador
 */
public class OpcionMenu implements Serializable {
    
    /** Creates a new instance of OpcionMenu */
    public OpcionMenu(String pNombre, String pJSP, boolean pEsInicial) {
        this.setANombreOpcion( pNombre );
        this.setAArchivoJSP( pJSP );
        this.setEsInicial( pEsInicial );
    }

    /**
     * Holds value of property aNombreOpcion.
     */
    private String aNombreOpcion;

    /**
     * Getter for property aNombreOpcion.
     * @return Value of property aNombreOpcion.
     */
    public String getANombreOpcion() {

        return this.aNombreOpcion;
    }

    /**
     * Setter for property aNombreOpcion.
     * @param aNombreOpcion New value of property aNombreOpcion.
     */
    public void setANombreOpcion(String aNombreOpcion) {

        this.aNombreOpcion = aNombreOpcion;
    }

    /**
     * Holds value of property aArchivoJSP.
     */
    private String aArchivoJSP;

    /**
     * Getter for property aArchivoJSP.
     * @return Value of property aArchivoJSP.
     */
    public String getAArchivoJSP() {

        return this.aArchivoJSP;
    }

    /**
     * Setter for property aArchivoJSP.
     * @param aArchivoJSP New value of property aArchivoJSP.
     */
    public void setAArchivoJSP(String aArchivoJSP) {

        this.aArchivoJSP = aArchivoJSP;
    }

    /**
     * Holds value of property esInicial.
     */
    private boolean esInicial;

    /**
     * Getter for property esInicial.
     * @return Value of property esInicial.
     */
    public boolean isEsInicial() {

        return this.esInicial;
    }

    /**
     * Setter for property esInicial.
     * @param esInicial New value of property esInicial.
     */
    public void setEsInicial(boolean esInicial) {

        this.esInicial = esInicial;
    }
    
    
}
