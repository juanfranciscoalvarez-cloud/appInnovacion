/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 * @author Administrador
 */
public class Asignatura {
    private String nroIdenProf;
    private String nombreProfesor;
    private String apellidoProfesor;
    private String nroAsignatura;
    private String nombreAsignatura;
    private String grupo;
    private String numGrupos;
    private String nroPrograma;
    private String nombrePrograma;
    private String eMail;
    private String nombreSede;
    private String nroSede;
    private String nombreFacultad;
    private String nroFacultad;
    private String numEstudiantes;
    private String nroCurso;
    private String nroLaboratorio;
    private String numSolicitud;
        /**
     * Constructor para casos generales
     * @param pNroIdenProf
     * @param pNombreProfesor
     * @param pNombrePrograma
     * @param pNroAsignatura
     * @param pNombreAsignatura
     * @param pGrupo
     * @param pEmail
     * @param pNombreSede
     * @param pNroSede 
     */
     public Asignatura( String pNroIdenProf, String pApellidoProfesor ,
                        String pNombreProfesor,
                        String pNombrePrograma,String pNroPrograma,
                        String pNroAsignatura,
                        String pNombreAsignatura,
                        String pEmail, String pNombreSede, String pNroSede,
                        String pNombreFacultad,String pNroFacultad, String pNroCurso,
                        String pNroLaboratorio)
    {
        this.setNombreAsignatura(pNombreAsignatura);
        this.setNroIdenProf( pNroIdenProf);
        this.setApellidoProfesor(pApellidoProfesor);
        this.setNombreProfesor(pNombreProfesor);
        this.setNombrePrograma(pNombrePrograma);
        this.setNroPrograma(pNroPrograma);
        this.setNroAsignatura(pNroAsignatura);
   //     this.setGrupo(pGrupo);
        this.seteMail(pEmail);
        this.setNombreSede(pNombreSede);
        this.setNroSede(pNroSede);
    //    this.setNombreSede(nombreSede);
     //   this.setNumEstudiantes(pNumEstudiantes);
        this.setNroFacultad(pNroFacultad);
        this.setNombreFacultad(pNombreFacultad);
        this.setNroCurso(pNroCurso);
        this.setNroLaboratorio(pNroLaboratorio);
        
    }
      /**
     * Constructor para casos generales
     * @param pNroIdenProf
     * @param pNombreProfesor
     * @param pNombrePrograma
     * @param pNroAsignatura
     * @param pNombreAsignatura
     * @param pGrupo
     * @param pEmail
     * @param pNombreSede
     * @param pNroSede 
     */
     public Asignatura( String pNroIdenProf, String pNombreProfesor,
                        String pNombrePrograma, String pNroAsignatura,
                        String pNombreAsignatura,String pGrupo,
                        String pEmail, String pNombreSede, String pNroSede,
                        String pNumEstudiantes)
    {
        this.setNombreAsignatura(pNombreAsignatura);
        this.setNroIdenProf( pNroIdenProf);
        this.setNombreProfesor(pNombreProfesor);
        this.setNombrePrograma(pNombrePrograma);
        this.setNroAsignatura(pNroAsignatura);
        this.setGrupo(pGrupo);
        this.seteMail(pEmail);
        this.setNombreSede(pNombreSede);
        this.setNroSede(pNroSede);
        this.setNumEstudiantes(pNumEstudiantes);
    }
           /**
     * Constructor para casos generales
     * @param pNroIdenProf
     * @param pNombreProfesor
     * @param pNombrePrograma
     * @param pNroAsignatura
     * @param pNombreAsignatura
     * @param pGrupo
     * @param pEmail
     * @param pNombreSede
     * @param pNroSede 
     */
     public Asignatura( String pNroIdenProf, String pNombreProfesor,
                        String pNombrePrograma, String pNroAsignatura,
                        String pNombreAsignatura,String pGrupo,
                        String pEmail, String pNombreSede, String pNroSede,
                        String pNumEstudiantes,String pNumSolicitud)
    {
        this.setNombreAsignatura(pNombreAsignatura);
        this.setNroIdenProf( pNroIdenProf);
        this.setNombreProfesor(pNombreProfesor);
        this.setNombrePrograma(pNombrePrograma);
        this.setNroAsignatura(pNroAsignatura);
        this.setGrupo(pGrupo);
        this.seteMail(pEmail);
        this.setNombreSede(pNombreSede);
        this.setNroSede(pNroSede);
        this.setNumEstudiantes(pNumEstudiantes);
        this.setNumSolicitud(pNumSolicitud);
    }
    /**  
      * Constructuro utilizado para consultar los números de grupos y estudiantes 
      * @param pNombrePrograma
      * @param pNroAsignatura
      * @param pNombreAsignatura
      * @param pGrupos
      * @param pEstudiantes 
      */ 
    public Asignatura( String pNombrePrograma, String pNroAsignatura,
                        String pNombreAsignatura,String pGrupos,
                        String pEstudiantes)
    {
        this.setNombrePrograma(pNombrePrograma);
        this.setNroAsignatura(pNroAsignatura);
        this.setNombreAsignatura(pNombreAsignatura);
        this.setNumGrupos(pGrupos);
        this.setNumEstudiantes(pEstudiantes);
    }

    /**}
     * CONSTRUCTOR PARA LA INFORMACIÓN DE ESTUDIANTS
     * 
     */
    public Asignatura( String pNombrePrograma, String pNroAsignatura,
                        String pNombreAsignatura,String pNombreSede,
                        String pGrupo,String pEstudiantes)
    {
        this.setNombrePrograma(pNombrePrograma);
        this.setNroAsignatura(pNroAsignatura);
        this.setNombreAsignatura(pNombreAsignatura);
        this.setNombreSede(pNombreSede);
        this.setGrupo(pGrupo);
        this.setNumEstudiantes(pEstudiantes);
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
     * @return the nroAsignatura
     */
    public String getNroAsignatura() {
        return nroAsignatura;
    }

    /**
     * @param nroAsignatura the nroAsignatura to set
     */
    public void setNroAsignatura(String nroAsignatura) {
        this.nroAsignatura = nroAsignatura;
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
     * @return the nroPrograma
     */
    public String getNroPrograma() {
        return nroPrograma;
    }

    /**
     * @param nroPrograma the nroPrograma to set
     */
    public void setNroPrograma(String nroPrograma) {
        this.nroPrograma = nroPrograma;
    }

    /**
     * @return the nombrePrograma
     */
    public String getNombrePrograma() {
        return nombrePrograma;
    }

    /**
     * @param nombrePrograma the nombrePrograma to set
     */
    public void setNombrePrograma(String nombrePrograma) {
        this.nombrePrograma = nombrePrograma;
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
     * @return the nroSede
     */
    public String getNroSede() {
        return nroSede;
    }

    /**
     * @param nroSede the nroSede to set
     */
    public void setNroSede(String nroSede) {
        this.nroSede = nroSede;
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
     * @return the nroFacultad
     */
    public String getNroFacultad() {
        return nroFacultad;
    }

    /**
     * @param nroFacultad the nroFacultad to set
     */
    public void setNroFacultad(String nroFacultad) {
        this.nroFacultad = nroFacultad;
    }

    /**
     * @return the numGrupos
     */
    public String getNumGrupos() {
        return numGrupos;
    }

    /**
     * @param numGrupos the numGrupos to set
     */
    public void setNumGrupos(String numGrupos) {
        this.numGrupos = numGrupos;
    }

    /**
     * @return the numEstudiantes
     */
    public String getNumEstudiantes() {
        return numEstudiantes;
    }

    /**
     * @param numEstudiantes the numEstudiantes to set
     */
    public void setNumEstudiantes(String numEstudiantes) {
        this.numEstudiantes = numEstudiantes;
    }

    /**
     * @return the nroCurso
     */
    public String getNroCurso() {
        return nroCurso;
    }

    /**
     * @param nroCurso the nroCurso to set
     */
    public void setNroCurso(String nroCurso) {
        this.nroCurso = nroCurso;
    }

    /**
     * @return the nroLaboratorio
     */
    public String getNroLaboratorio() {
        return nroLaboratorio;
    }

    /**
     * @param nroLaboratorio the nroLaboratorio to set
     */
    public void setNroLaboratorio(String nroLaboratorio) {
        this.nroLaboratorio = nroLaboratorio;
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
     * @return the numSolicitud
     */
    public String getNumSolicitud() {
        return numSolicitud;
    }

    /**
     * @param numSolicitud the numSolicitud to set
     */
    public void setNumSolicitud(String numSolicitud) {
        this.numSolicitud = numSolicitud;
    }
    
    
    
}
