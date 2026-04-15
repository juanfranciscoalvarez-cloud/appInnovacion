/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author elopez
 */
public class ProfesorSIRA {
    private String documentoProfesor="";
    private String apellidoProfesor="";
    private String nombreProfesor="";
    private String programaAcademico="";
    private String codigoAsignatura="";
    private String nombreAsignatura="";
    private String grupo="";
    private String email="";
    private String nombreSede="";
    private String nombreFacultad="";
    private String numeroPeriodo="";
    private String estudiantes="";

    public String getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(String estudiantes) {
        this.estudiantes = estudiantes;
    }

    public String getNumeroPeriodo() {
        return numeroPeriodo;
    }

    public void setNumeroPeriodo(String numeroPeriodo) {
        this.numeroPeriodo = numeroPeriodo;
    }
    
    
    public ProfesorSIRA(String documentoProfesor,
            String apellidoProfesor, String nombreProfesor, String programaAcademico,
            String codigoAsignatura, String nombreAsignatura, String grupo, String estudiantes, String email,
            String nombreSede,String nombreFacultad, String numeroPeriodo)
    {
      
           this.setDocumentoProfesor(documentoProfesor);
           this.setApellidoProfesor(apellidoProfesor);
           this.setNombreProfesor(nombreProfesor);
           this.setProgramaAcademico(programaAcademico);
           this.setCodigoAsignatura(codigoAsignatura);
           this.setNombreAsignatura(nombreAsignatura);
           this.setGrupo(grupo);
           this.setEmail(email);
           this.setNombreSede(nombreSede);
           this.setNombreFacultad(nombreFacultad);
           this.setNumeroPeriodo(numeroPeriodo);
    } 
        


    /**
     * @return the documentoProfesor
     */
    public String getDocumentoProfesor() {
        return documentoProfesor;
    }

    /**
     * @param documentoProfesor the documentoProfesor to set
     */
    public void setDocumentoProfesor(String documentoProfesor) {
        this.documentoProfesor = documentoProfesor;
    }

    /**
     * @return the apellidoProfesor
     */
    public String getApellidoProfesor() {
        return apellidoProfesor;
    }

    /**
     * @param apellidoProfesor the apellidoProfesor to set
     */
    public void setApellidoProfesor(String apellidoProfesor) {
        this.apellidoProfesor = apellidoProfesor;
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
     * @return the programaAcademico
     */
    public String getProgramaAcademico() {
        return programaAcademico;
    }

    /**
     * @param programaAcademico the programaAcademico to set
     */
    public void setProgramaAcademico(String programaAcademico) {
        this.programaAcademico = programaAcademico;
    }

    /**
     * @return the codigoAsignatura
     */
    public String getCodigoAsignatura() {
        return codigoAsignatura;
    }

    /**
     * @param codigoAsignatura the codigoAsignatura to set
     */
    public void setCodigoAsignatura(String codigoAsignatura) {
        this.codigoAsignatura = codigoAsignatura;
    }

    /**
     * @return the nombreAsignatura
     */
    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    /**
     * @param nombreAsignatura the nombreAsignatura to set
     */
    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }

    /**
     * @return the grupo
     */
    public String getGrupo() {
        return grupo;
    }

    /**
     * @param grupo the grupo to set
     */
    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the nombreSede
     */
    public String getNombreSede() {
        return nombreSede;
    }

    /**
     * @param nombreSede the nombreSede to set
     */
    public void setNombreSede(String nombreSede) {
        this.nombreSede = nombreSede;
    }

    /**
     * @return the nombreFacultad
     */
    public String getNombreFacultad() {
        return nombreFacultad;
    }

    /**
     * @param nombreFacultad the nombreFacultad to set
     */
    public void setNombreFacultad(String nombreFacultad) {
        this.nombreFacultad = nombreFacultad;
    }
    
}
