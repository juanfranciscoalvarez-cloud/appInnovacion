/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author elopez
 */
public class Solicitud {
    
    private long idSolicitud;
    private String nombrePrograma="";
    private String codigoAsignatura;
    private String nombreAsignatura="";
    private String estadoSolicitud="R";
    private String observaciones="";
    private String restaurar="";
    private String nroIdenCoordinador="";
    private String nombreCoordinador="";
    private String usuarioSolicito="";
    private String fechaSolicitud="";
    private String fechaAtendido="";
    private String usuarioAtendio="";
    private String observacionAtencion="";
    private String observacionNotificacion="";
    private String todosLosGrupos="N";

    public String getNombreCoordinador() {
        return nombreCoordinador;
    }

    public void setNombreCoordinador(String nombreCoordinador) {
        this.nombreCoordinador = nombreCoordinador;
    }

    public String getTodosLosGrupos() {
        return todosLosGrupos;
    }

    public void setTodosLosGrupos(String todosLosGrupos) {
        this.todosLosGrupos = todosLosGrupos;
    }

    public String getObservacionNotificacion() {
        return observacionNotificacion;
    }

    public void setObservacionNotificacion(String observacionNotificacion) {
        this.observacionNotificacion = observacionNotificacion;
    }
    private String fechaNotificacion="";
    private String grupos="";
    private String idMoodle="";
    private String numSolicitudes="";

    
    public Solicitud (long idSolicitud, String nombrePrograma,
            String codigoAsignatura, String nombreAsignatura, String pEstadoSolicitud,
            String nroIdenCoordinador, String nombreCoordinador,
            String observaciones, String restaurar, String usuarioSolicito, 
            String fechaSolicitud,String fechaAtencion, String fechaNotificacion,
            String usuarioAtendio, String observacionesAtencion, String observacionesNotificacion,
            String idMoodle) {
        this.setIdSolicitud(idSolicitud);
        this.setNombrePrograma(nombrePrograma);
        this.setNombreAsignatura(nombreAsignatura);
        this.setCodigoAsignatura(codigoAsignatura);
        this.setEstadoSolicitud(pEstadoSolicitud);
        this.setNroIdenCoordinador(nroIdenCoordinador);
        this.setnombreCoordinador(nombreCoordinador);
        this.setObservaciones(observaciones);
        this.setRestaurar(restaurar);
        this.setUsuarioSolicito(usuarioSolicito);
        this.setFechaSolicitud(fechaSolicitud);
        this.setFechaAtendido(fechaAtencion);
        this.setFechaNotificacion(fechaNotificacion);
        this.setUsuarioAtendio(usuarioAtendio);
        this.setObservacionAtencion(observacionesAtencion);
        this.setObservacionNotificacion(observacionesNotificacion);
        this.setIdMoodle(idMoodle);
        
    } 
    /**
     * Construye una solicitud con el total de solicitudes por estado
     * @param nombrePrograma
     * @param estadoSolicitud
     * @param numeroCursos 
     */
     public Solicitud (String nombrePrograma,String estadoSolicitud,
            String numeroSolicitudes) {
        this.setNombrePrograma(nombrePrograma);
        this.setEstadoSolicitud(estadoSolicitud);
        this.setNumSolicitudes(numeroSolicitudes);
     }
     public Solicitud (long idSolicitud, String nombrePrograma,
            String codigoAsignatura, String nombreAsignatura, String estadoSolicitud,
            String grupos) {
        this.setIdSolicitud(idSolicitud);
        this.setNombrePrograma(nombrePrograma);
        this.setNombreAsignatura(nombreAsignatura);
        this.setCodigoAsignatura(codigoAsignatura);
        this.setEstadoSolicitud(estadoSolicitud);
        this.setNroIdenCoordinador(nroIdenCoordinador);
        this.setGrupos(grupos);
        
    }     
    /**
     * @return the idSolicitud
     */
    public long getIdSolicitud()
   {
        return idSolicitud;
    }

    /**
     * @param idSolicitud the idSolicitud to set
     */
    public void setIdSolicitud(long idSolicitud) {
        this.idSolicitud = idSolicitud;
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
        this.nombreAsignatura = Utilidades.pasarMayusInicial(nombreAsignatura);
    }

    /**
     * @return the estadoSolicitud
     */
    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    /**
     * @param estadoSolicitud the estadoSolicitud to set
     */
    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    /**
     * @return the observaciones
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones the observaciones to set
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * @return the restaurar
     */
    public String getRestaurar() {
        return restaurar;
    }

    /**
     * @param restaurar the restaurar to set
     */
    public void setRestaurar(String restaurar) {
        this.restaurar = restaurar;
    }

    /**
     * @return the usuarioSolicito
     */
    public String getUsuarioSolicito() {
        return usuarioSolicito;
    }

    /**
     * @param usuarioSolicito the usuarioSolicito to set
     */
    public void setUsuarioSolicito(String usuarioSolicito) {
        this.usuarioSolicito = usuarioSolicito;
    }

    /**
     * @return the fechaSolicitud
     */
    public String getFechaSolicitud() {
        return fechaSolicitud;
    }

    /**
     * @param fechaSolicitud the fechaSolicitud to set
     */
    public void setFechaSolicitud(String fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    /**
     * @return the fechaAtendido
     */
    public String getFechaAtendido() {
        return fechaAtendido;
    }

    /**
     * @param fechaAtendido the fechaAtendido to set
     */
    public void setFechaAtendido(String fechaAtendido) {
        this.fechaAtendido = fechaAtendido;
    }

    /**
     * @return the usuarioAtendio
     */
    public String getUsuarioAtendio() {
        return usuarioAtendio;
    }

    /**
     * @param usuarioAtendio the usuarioAtendio to set
     */
    public void setUsuarioAtendio(String usuarioAtendio) {
        this.usuarioAtendio = usuarioAtendio;
    }

    /**
     * @return the observacionAtencion
     */
    public String getObservacionAtencion() {
        return observacionAtencion;
    }

    /**
     * @param observacionAtencion the observacionAtencion to set
     */
    public void setObservacionAtencion(String observacionAtencion) {
        this.observacionAtencion = observacionAtencion;
    }

    /**
     * @return the fechaNotificacion
     */
    public String getFechaNotificacion() {
        return fechaNotificacion;
    }

    /**
     * @param fechaNotificacion the fechaNotificacion to set
     */
    public void setFechaNotificacion(String fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    /**
     * @return the nombreCoordinador
     */
    public String getnombreCoordinador() {
        return nombreCoordinador;
    }

    /**
     * @param nombreCoordinador the nombreCoordinador to set
     */
    public void setnombreCoordinador(String nombreCoordinador) {
        this.nombreCoordinador = nombreCoordinador;
    }

    /**
     * @return the nroIdenCoordinador
     */
    public String getNroIdenCoordinador() {
        return nroIdenCoordinador;
    }

    /**
     * @param nroIdenCoordinador the nroIdenCoordinador to set
     */
    public void setNroIdenCoordinador(String nroIdenCoordinador) {
        this.nroIdenCoordinador = nroIdenCoordinador;
    }

    /**
     * @return the grupos
     */
    public String getGrupos() {
        return grupos;
    }

    /**
     * @param grupos the grupos to set
     */
    public void setGrupos(String grupos) {
        this.grupos = grupos;
    }

    /**
     * @return the idMoodle
     */
    public String getIdMoodle() {
        return idMoodle;
    }

    /**
     * @param idMoodle the idMoodle to set
     */
    public void setIdMoodle(String idMoodle) {
        this.idMoodle = idMoodle;
    }

    /**
     * @return the numSolicitudes
     */
    public String getNumSolicitudes() {
        return numSolicitudes;
    }

    /**
     * @param numSolicitudes the numSolicitudes to set
     */
    public void setNumSolicitudes(String numSolicitudes) {
        this.numSolicitudes = numSolicitudes;
    }
    
}
