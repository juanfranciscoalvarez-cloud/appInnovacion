/*
 * Usuario.java
 *
 * Created on 20 de diciembre de 2005, 12:37
 */

package Modelo;

/**
 *
 * @author angela
 */
public class Usuario {
        
        private String userName;
        private String nombrePersona;
        private String claveUsuario;
        private String rolUsuario;
    
    /** Creates a new instance of Usuario */
    public Usuario() {
        userName="";
        nombrePersona="";
        claveUsuario="";
        rolUsuario="";
    }

    /**
     * @return the userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * @param userName the userName to set
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * @return the nombrePersona
     */
    public String getNombrePersona() {
        return nombrePersona;
    }

    /**
     * @param nombrePersona the nombrePersona to set
     */
    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    /**
     * @return the claveUsuario
     */
    public String getClaveUsuario() {
        return claveUsuario;
    }

    /**
     * @param claveUsuario the claveUsuario to set
     */
    public void setClaveUsuario(String claveUsuario) {
        this.claveUsuario = claveUsuario;
    }

    /**
     * @return the rolUsuario
     */
    public String getRolUsuario() {
        return rolUsuario;
    }

    /**
     * @param rolUsuario the rolUsuario to set
     */
    public void setRolUsuario(String rolUsuario) {
        this.rolUsuario = rolUsuario;
    }
}
