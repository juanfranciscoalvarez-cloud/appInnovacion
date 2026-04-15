/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author elopez
 */
public class Parametro {
    private String fechaActualizacionMoodlePro;
    private String fechaActualizacionMoodleEs;
    private String totalRegistrosMoodlePro;
    private String totalRegistrosMoodleEs;
    private String textoM="";

    
    public Parametro(String pFechaMP, String pRegMP, String pFechaME, String pRegME, String pTextoM )
    {
        this.setFechaActualizacionMoodleEs(pFechaME);
        this.setFechaActualizacionMoodlePro(pFechaMP);
        this.setTotalRegistrosMoodleEs(pRegME);
        this.setTotalRegistrosMoodlePro(pRegMP);
        this.setTextoM(pTextoM);
    }   
    /**
     * @return the fechaActualizacionMoodlePro
     */
    public String getFechaActualizacionMoodlePro() {
        return fechaActualizacionMoodlePro;
    }

    /**
     * @param fechaActualizacionMoodlePro the fechaActualizacionMoodlePro to set
     */
    public void setFechaActualizacionMoodlePro(String fechaActualizacionMoodlePro) {
        this.fechaActualizacionMoodlePro = fechaActualizacionMoodlePro;
    }

    /**
     * @return the fechaActualizacionMoodleEs
     */
    public String getFechaActualizacionMoodleEs() {
        return fechaActualizacionMoodleEs;
    }

    /**
     * @param fechaActualizacionMoodleEs the fechaActualizacionMoodleEs to set
     */
    public void setFechaActualizacionMoodleEs(String fechaActualizacionMoodleEs) {
        this.fechaActualizacionMoodleEs = fechaActualizacionMoodleEs;
    }

    /**
     * @return the totalRegistrosMoodlePro
     */
    public String getTotalRegistrosMoodlePro() {
        return totalRegistrosMoodlePro;
    }

    /**
     * @param totalRegistrosMoodlePro the totalRegistrosMoodlePro to set
     */
    public void setTotalRegistrosMoodlePro(String totalRegistrosMoodlePro) {
        this.totalRegistrosMoodlePro = totalRegistrosMoodlePro;
    }

    /**
     * @return the totalRegistrosMoodleEs
     */
    public String getTotalRegistrosMoodleEs() {
        return totalRegistrosMoodleEs;
    }

    /**
     * @param totalRegistrosMoodleEs the totalRegistrosMoodleEs to set
     */
    public void setTotalRegistrosMoodleEs(String totalRegistrosMoodleEs) {
        this.totalRegistrosMoodleEs = totalRegistrosMoodleEs;
    }

    /**
     * @return the textoM
     */
    public String  getTextoM() {
        return textoM;
    }

    /**
     * @param textoM the textoM to set
     */
    public void setTextoM(String  textoM) {
        this.textoM = textoM;
    }

}
