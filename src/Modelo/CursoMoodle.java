/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author elopez
 */
public class CursoMoodle {

    private String id = "";
    private String nombreCorto = "";
    private String nombreLargo = "";

    public CursoMoodle(String id, String nombreLargo, String nombreCorto) {
        this.setId(id);
        this.setNombreCorto(nombreCorto);
        this.setNombreLargo(nombreLargo);
    }

    /**
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(String id) {
        this.id = id;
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
     * @return the nombreLargo
     */
    public String getNombreLargo() {
        return nombreLargo;
    }

    /**
     * @param nombreLargo the nombreLargo to set
     */
    public void setNombreLargo(String nombreLargo) {
        this.nombreLargo = nombreLargo;
    }

}
