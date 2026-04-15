/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author elopez
 */
public class EstudianteSIRA {
    private String codigoEstudiante="";
    private String documentoEstudiante="";
    private String apellidoEstudiante="";
    private String nombreEstudiante="";
    private String programaAcademico="";
    private String codigoAsignatura="";
    private String nombreAsignatura="";
    private String grupo="";
    private String email="";
    private String nombreSede="";
    private String nombreFacultad="";
    private String numeroPeriodo="";
    private String estado="";  //Agrega Alfredo

    public String getNumeroPeriodo() {
        return numeroPeriodo;
    }

    public void setNumeroPeriodo(String numeroPeriodo) {
        this.numeroPeriodo = numeroPeriodo;
    }
    
    
    public EstudianteSIRA(String codigoEstudiante, String documentoEstudiante,
            String apellidoEstudiante, String nombreEstudiante, String programaAcademico,
            String codigoAsignatura, String nombreAsignatura, String grupo, String email,
            String nombreSede,String nombreFacultad, String numeroPeriodo, String estado) //Agrega alfredo String estado
    {
           this.setCodigoEstudiante(codigoEstudiante);
           this.setDocumentoEstudiante(documentoEstudiante);
           this.setApellidoEstudiante(apellidoEstudiante);
           this.setNombreEstudiante(nombreEstudiante);
           this.setProgramaAcademico(programaAcademico);
           this.setCodigoAsignatura(codigoAsignatura);
           this.setNombreAsignatura(nombreAsignatura);
           this.setGrupo(grupo);
           this.setEmail(email);
           this.setNombreSede(nombreSede);
           this.setNombreFacultad(nombreFacultad);
           this.setNumeroPeriodo(numeroPeriodo);
           this.setEstado(estado);  //Agrega Alfredo
    } 
        

    /**
     * @return the codigoEstudiante
     */
    public String getCodigoEstudiante() {
        return codigoEstudiante;
    }

    /**
     * @param codigoEstudiante the codigoEstudiante to set
     */
    final  public void setCodigoEstudiante(String codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }

    /**
     * @return the documentoEstudiante
     */
    public String getDocumentoEstudiante() {
        return documentoEstudiante;
    }

    /**
     * @param documentoEstudiante the documentoEstudiante to set
     */
    public void setDocumentoEstudiante(String documentoEstudiante) {
        this.documentoEstudiante = documentoEstudiante;
    }

    /**
     * @return the apellidoEstudiante
     */
    public String getApellidoEstudiante() {
        return apellidoEstudiante;
    }

    /**
     * @param apellidoEstudiante the apellidoEstudiante to set
     */
    public void setApellidoEstudiante(String apellidoEstudiante) {
        this.apellidoEstudiante = apellidoEstudiante;
    }

    /**
     * @return the nombreEstudiante
     */
    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    /**
     * @param nombreEstudiante the nombreEstudiante to set
     */
    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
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
    /**
     * @param estado the estado to set
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return the nombreSede
     */
    public String getEstado() {
        return estado;
    }
    
}
