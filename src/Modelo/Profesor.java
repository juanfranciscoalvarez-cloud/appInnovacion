/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author Administrador
 */
public class Profesor {
    private String nroIdenProf;
    private String nombreProfesor;
    private String eMail;

    public Profesor(String pNroIdenProf, String pNombreProfesor, 
                    String pEMail )
    {
        this.setNroIdenProf(pNroIdenProf);
        this.setNombreProfesor(pNombreProfesor);
        this.seteMail(pEMail);
    }
    
    /**
     * @return the nroIdenProf
     */
    public String getNroIdenProf() {
        return nroIdenProf;
    }

    /**
     * @param nroIdenProf the nroIdenProf to set
     */
    public void setNroIdenProf(String nroIdenProf) {
        this.nroIdenProf = nroIdenProf;
    }

    /**
     * @return the nombreProfesor
     */
    public String getNombreProfesor() {
        return nombreProfesor;
    }

    /**
     * @param nombreProfesor the nombreProfesor to set
     */
    public void setNombreProfesor(String nombreProfesor) {
        this.nombreProfesor = nombreProfesor;
    }

    /**
     * @return the eMail
     */
    public String geteMail() {
        return eMail;
    }

    /**
     * @param eMail the eMail to set
     */
    public void seteMail(String eMail) {
        this.eMail = eMail;
    }
    
    
}
