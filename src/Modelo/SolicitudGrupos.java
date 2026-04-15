/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author elopez
 */
public class SolicitudGrupos {
    
    private Solicitud solicitud=null;
    private String nroIdenProf="";
    private String nombreProfesor="";
    private String eMail="";
    private String grupo="";
    private String nroSede="";
    private String Sede="";
    private String numEstudiantes="";

    
    public SolicitudGrupos(Solicitud pSolicitud, String nroIdenProf, String nombreProfesor,
            String eMail, String grupo, String nroSede, String sede, String numEstudiantes)
    {
     //   System.out.println("idS=" + pSolicitud.getIdSolicitud());
        this.setSolicitud(pSolicitud);
        this.setNroIdenProf(nroIdenProf);
        this.setNombreProfesor(nombreProfesor);
        this.seteMail(eMail);
        this.setGrupo(grupo);
        this.setNroSede(nroSede);
        this.setSede(sede);
        this.setNumEstudiantes(numEstudiantes);
     
    }       
    /**
     * @return the solicitud
     */
    public Solicitud getSolicitud() {
        return solicitud;
    }

    /**
     * @param solicitud the solicitud to set
     */
    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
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
        this.nombreProfesor = Utilidades.pasarMayusInicial(nombreProfesor);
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
        this.eMail = Utilidades.pasarMayusInicial(eMail);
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
     * @return the Sede
     */
    public String getSede() {
        return Sede;
    }

    /**
     * @param Sede the Sede to set
     */
    public void setSede(String Sede) {
        this.Sede = Sede;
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
    
}