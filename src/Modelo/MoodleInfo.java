/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author elopez
 */
public class MoodleInfo {

    private String grupo = "";
    private String estudiantes = "";
    private String profesor = "";
    private String rol = "";
    private String correo = "";
    private String nombreCurso = "";
    private String nombreCorto = "";
    private String idCurso = "";

    public MoodleInfo(String pNombreCurso, String pNombreCorto,
            String pIdCurso, String pGrupo, String pEstudiantes,
            String pProfesor, String pRol, String pCorreo) {
        this.setNombreCurso(pNombreCurso);
        this.setNombreCorto(pNombreCorto);
        this.setIdCurso(pIdCurso);
        this.setGrupo(pGrupo);
        this.setEstudiantes(pEstudiantes);
        this.setProfesor(pProfesor);
        this.setRol(pRol);
        this.setCorreo(pCorreo);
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
     * @return the estudiantes
     */
    public String getEstudiantes() {
        return estudiantes;
    }

    /**
     * @param estudiantes the estudiantes to set
     */
    public void setEstudiantes(String estudiantes) {
        this.estudiantes = estudiantes;
    }

    /**
     * @return the profesor
     */
    public String getProfesor() {
        return profesor;
    }

    /**
     * @param profesor the profesor to set
     */
    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    /**
     * @return the rol
     */
    public String getRol() {
        return rol;
    }

    /**
     * @param rol the rol to set
     */
    public void setRol(String rol) {
        this.rol = rol;
    }

    /**
     * @return the correo
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * @param correo the correo to set
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * @return the nombreCurso
     */
    public String getNombreCurso() {
        return nombreCurso;
    }

    /**
     * @param nombreCurso the nombreCurso to set
     */
    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    /**
     * @return the nombreCorto
     */
    public String getNombreCorto() {
        return nombreCorto;
    }

    /**
     * @param nombreCorto the nombreCorto to set
     */
    public void setNombreCorto(String nombreCorto) {
        this.nombreCorto = nombreCorto;
    }

    /**
     * @return the idCurso
     */
    public String getIdCurso() {
        return idCurso;
    }

    /**
     * @param idCurso the idCurso to set
     */
    public void setIdCurso(String idCurso) {
        this.idCurso = idCurso;
    }
}
