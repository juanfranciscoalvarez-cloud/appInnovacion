/**
 *  Pantalla.java
 *  Fachada del paquete modelo y de  la Aplicación
 *
 */
package Modelo;

import DAO.*;
import java.sql.*;
import java.util.*;
import java.sql.Connection;

/**
 *
 * @author enll
 */
public class Fachada {

    private static ConexionSolicitudes conecta;
    ConexionMoodle conexionMoodle;
    Connection con;

    /**
     * @return the conecta
     */
    public static ConexionSolicitudes getConecta() {
        if (conecta == null) {
            conecta = new ConexionSolicitudes();
        }
        return conecta;
    }

    /**
     * @param aConecta the conecta to set
     */
    public static void setConecta(ConexionSolicitudes aConecta) {
        conecta = aConecta;
    }

    public Fachada() {
        conecta = new ConexionSolicitudes();
        con = null;

    }

    public ArrayList getInfoGruposCursoMoodle(String pIdCurso) {
        conexionMoodle = new ConexionMoodle();
        con = conexionMoodle.getConexionMoodle();
        DaoMoodle dao = new DaoMoodle(con);
        return dao.getInfoGruposCursoMoodle(pIdCurso);
    }

    public ArrayList getInfoGruposYEstudiantesCursoMoodle(String pIdCurso) {
        conexionMoodle = new ConexionMoodle();
        con = conexionMoodle.getConexionMoodle();
        DaoMoodle dao = new DaoMoodle(con);
        return dao.getInfoGruposYEstudiantesCursoMoodle(pIdCurso);
    }

    /**
     * Devuelve el listado de Asignaturas, con numero grupos y estudiantes
     *
     * @param pPrograma
     * @return
     */
    public ArrayList getDetalleGrupos(String pPrograma, String pNroAsignatura) {
        con = getConecta().getConexionSCCFesad();
        DaoAsignatura dao = new DaoAsignatura(con);
        ArrayList grupos_ = dao.getDetalleGrupos(pPrograma, pNroAsignatura);
        getConecta().cerrarConexion(con);
        return grupos_;

    }

    public ArrayList<Solicitud> getSolicitudes(String pPrograma, String pEstado) {
        //con = getConecta().getConexionSCCFesad();        
        DaoSolicitud dao = new DaoSolicitud();//con);
        ArrayList<Solicitud> solicitudes_ = dao.getSolicitudes(pPrograma, pEstado);
        //      getConecta().cerrarConexion(con);
        return solicitudes_;

    }

    public ArrayList<CursoMoodle> getCursosMoodle() {
        conexionMoodle = new ConexionMoodle();
        con = conexionMoodle.getConexionMoodle();
        DaoMoodle dao = new DaoMoodle(con);
        ArrayList<CursoMoodle> cursos_ = dao.getCursoMoodle();
        getConecta().cerrarConexion(con);
        return cursos_;

    }

    public CursoMoodle getInfoCursoMoodle(String idCurso) {
        conexionMoodle = new ConexionMoodle();
        con = conexionMoodle.getConexionMoodle();
        DaoMoodle dao = new DaoMoodle(con);
        CursoMoodle curso_ = dao.getInfoCursoMoodle(idCurso);
        getConecta().cerrarConexion(con);
        return curso_;

    }

    /**
     * Devuelve la información del estudiante especificando el código o el
     * documento
     *
     * @param parmEstudiante     
     * @param filtro 
     * @return
     */
    public ArrayList<EstudianteSIRA> getAsignaturasEstudianteSIRA(String parmEstudiante, int filtro) { // Alfredo: se agrega parametro String pemail
        DaoEstudianteSIRA dao = new DaoEstudianteSIRA();
        return dao.getAsignaturasEstudianteSIRA(parmEstudiante, filtro);  //Alfredo: se agrega parametro pemail
    }

    /**
     * Devuelve la lista de asingaturas de un docente
     *
     * @param pDocumento
     * @return
     */
    public ArrayList<ProfesorSIRA> getAsignaturasDocenteSIRA(String pDocumento, int tipo) {
        DaoProfesorSIRA dao = new DaoProfesorSIRA();
        return dao.getAsignaturasProfesorSIRA(pDocumento, tipo);
    }

    public long getEstudiantesAsignatura(String pCodigoAsignatura, String pGrupo, String pPeriodo) {
        DaoEstudianteSIRA dao = new DaoEstudianteSIRA();
        return dao.getEstudiantesAsignatura(pCodigoAsignatura, pGrupo, pPeriodo);
    }

    /**
     * Devuelve el listado de solicitudes totales por el programa especificado o
     * todas
     *
     * @param pPrograma
     * @param pEstado
     * @return
     */
    public ArrayList<Solicitud> getTotalSolicitudes(String pPrograma, String pEstado) {
        //con = getConecta().getConexionSCCFesad();        
        DaoSolicitud dao = new DaoSolicitud();//con);
        ArrayList<Solicitud> solicitudes_ = dao.getTotalSolicitudes(pPrograma, pEstado);
        //getConecta().cerrarConexion(con);
        return solicitudes_;
    }

    /**
     *
     * @param idSolicitud
     * @param fechaAtencion
     * @param usuario
     * @param observaciones
     * @param fechaNotificacion
     * @param idMoodle
     * @param estadoSolicitud
     * @return
     */
    public long atenderSolicitud(String idSolicitud,
            String fechaAtencion,
            String usuario, String observaciones,
            String fechaNotificacion, String idMoodle,
            String estadoSolicitud) {
        long atencion_ = 0;
        //  con = getConecta().getConexionSCCFesad();        
        DaoSolicitud dao = new DaoSolicitud();//con);
        atencion_ = dao.atenderSolicitud(idSolicitud, fechaAtencion, usuario,
                observaciones, fechaNotificacion, idMoodle,
                estadoSolicitud);
        // getConecta().cerrarConexion(con);
        return atencion_;

    }

    /**
     * Actualiza la información de la notificación de un curso
     *
     * @param idSolicitud
     * @param fechaNotificacion
     * @param observacionesNotificacion
     * @return
     */
    public long notificarSolicitud(String idSolicitud,
            String fechaNotificacion,
            String observacionesNotificacion) {
        long atencion_ = 0;
        //  con = getConecta().getConexionSCCFesad();        
        DaoSolicitud dao = new DaoSolicitud();//con);
        atencion_ = dao.notificarSolicitud(idSolicitud, fechaNotificacion,
                observacionesNotificacion);
        // getConecta().cerrarConexion(con);
        return atencion_;

    }

    public Asignatura getInfoDocenteAsignatura(String pPrograma,
            String pNroAsignatura, String pGrupo) {
        setConecta(new ConexionSolicitudes());
        con = getConecta().getConexionSCCFesad();
        DaoAsignatura dao = new DaoAsignatura(con);
        Asignatura asignatura_ = dao.getInfoDocenteAsignatura(pPrograma, pNroAsignatura, pGrupo);
        getConecta().cerrarConexion(con);
        return asignatura_;
    }

    public Asignatura getInfoAsignaturaConNumEstudiantes(String pPrograma,
            String pNroAsignatura, String pGrupo) {
        setConecta(new ConexionSolicitudes());
        //     conexion_= Conexion.getConexionSistema();
        con = getConecta().getConexionSCCFesad();
        DaoAsignatura dao = new DaoAsignatura(con);
        Asignatura asignatura_ = dao.getInfoDocenteAsignatura(pPrograma, pNroAsignatura, pGrupo);
        //      getConecta().cerrarConexion(con);
        return asignatura_;
    }

    public long crearSolicitud(String pNombrePrograma, String pNroAsig,
            String pNombreAsignatura, String pFechaSolicitud,
            String pUsuarioSolicito, String pRestaurar,
            String pObservaciones,
            String pNroIdenCoordinador) {
        long creaS_ = 0;
        //con = getConecta().getConexionSCCFesad();        
        DaoSolicitud dao = new DaoSolicitud();//con);
        creaS_ = dao.crearSolicitud(pNombrePrograma, pNroAsig, pNombreAsignatura,
                pFechaSolicitud, pUsuarioSolicito, pRestaurar,
                pObservaciones, pNroIdenCoordinador);
        //getConecta().cerrarConexion(con);
        return creaS_;
    }

    /**
     * Crea una solicitud
     *
     * @param pNombrePrograma
     * @param pNroAsig
     * @param pNombreAsignatura
     * @param pFechaSolicitud
     * @param pUsuarioSolicito
     * @param pRestaurar
     * @param pObservaciones
     * @param pNroIdenCoordinador
     * @param pTodosLosGrupos
     * @return
     */
    public long crearSolicitud(String pNombrePrograma, String pNroAsig,
            String pNombreAsignatura, String pFechaSolicitud,
            String pUsuarioSolicito, String pRestaurar,
            String pObservaciones,
            String pNroIdenCoordinador, String pTodosLosGrupos) {
        long creaS_ = 0;
        //con = getConecta().getConexionSCCFesad();        
        DaoSolicitud dao = new DaoSolicitud();//con);
        creaS_ = dao.crearSolicitud(pNombrePrograma, pNroAsig, pNombreAsignatura,
                pFechaSolicitud, pUsuarioSolicito, pRestaurar,
                pObservaciones, pNroIdenCoordinador, pTodosLosGrupos);
        //getConecta().cerrarConexion(con);
        return creaS_;
    }

    /**
     * Devuelve el listado de inforamción de la solicitud
     *
     * @param pIdSolicitud
     * @return
     */
    public String getNumCursoDeSolicitud(String pIdSolicitud) {
        String numCurso = "";
//        con = getConecta().getConexionSCCFesad();        
        DaoSolicitudGrupos dao = new DaoSolicitudGrupos();//con);
        numCurso = dao.getNumCursoDeSolicitud(pIdSolicitud);
        //      getConecta().cerrarConexion(con);
        return numCurso;
    }

    /**
     * Devuelve el listado de inforamción de la solicitud
     *
     * @param pIdSolicitud
     * @return
     */
    public ArrayList<SolicitudGrupos> getSolicitudCompleta(String pIdSolicitud) {
        ArrayList<SolicitudGrupos> solGrupos_;
//        con = getConecta().getConexionSCCFesad();        
        DaoSolicitudGrupos dao = new DaoSolicitudGrupos();//con);
        solGrupos_ = dao.getSolicitudCompleta(pIdSolicitud);
        //      getConecta().cerrarConexion(con);
        return solGrupos_;
    }

    /**
     * Agrega un grupo de una solicitud
     *
     * @param pIdSolicitud
     * @param pNroIdenProf
     * @param pNombreProfesor
     * @param pEMail
     * @param pGrupo
     * @param pNroSede
     * @param pNombreSede
     * @param pNumeroEstudiantes
     *
     */
    public void crearSolicitudGrupo(String pIdSolicitud,
            String pNroIdenProf, String pNombreProfesor,
            String pEMail, String pGrupo, String pNroSede,
            String pNombreSede, String pNumeroEstudiantes) {

        con = getConecta().getConexionSCCFesad();
        DaoSolicitudGrupos dao = new DaoSolicitudGrupos();//con);
        dao.crearSolicitudGrupo(pIdSolicitud, pNroIdenProf,
                pNombreProfesor, pEMail, pGrupo, pNroSede,
                pNombreSede, pNumeroEstudiantes);
        //getConecta().cerrarConexion(con);
    }

    /**
     * Solicita el listado de profesores sin repetir
     *
     * @param pPrograma
     * @param pNroAsignatura
     * @return
     */
    public ArrayList getProfesoresDeAsignatura(String pPrograma, String pNroAsignatura) {
        setConecta(new ConexionSolicitudes());
        con = getConecta().getConexionSCCFesad();
        DaoProfesor dao = new DaoProfesor(con);
        ArrayList profs_ = dao.getProfesoresDeAsignatura(pPrograma, pNroAsignatura);
        getConecta().cerrarConexion(con);
        return profs_;

    }

    /**
     * Devuelve la información del profesor, dada la cédula
     */
    public Profesor getProfesor(String pNroIden) {
        Profesor prof_;
        con = getConecta().getConexionSCCFesad();
        DaoProfesor dao = new DaoProfesor(con);
        prof_ = dao.getProfesor(pNroIden);
        getConecta().cerrarConexion(con);
        return prof_;

    }

    public String getNombreAsignatura(String pPrograma, String pNroAsignatura) {
        String na_ = "";
        con = getConecta().getConexionSCCFesad();
        DaoAsignatura dao = new DaoAsignatura(con);
        na_ = dao.getNombreAsignatura(pPrograma, pNroAsignatura);
        getConecta().cerrarConexion(con);
        return na_;
    }

    public void insertarUsuario(Usuario BUsuario_) {

        con = getConecta().getConexionSCCFesad();
        DaoUsuario dao = new DaoUsuario(con);
        //pendiente dao.insertarUsuario(BUsuario_);
        try {
            con.close();
        } catch (SQLException sql) {
            System.out.println("Error insertando  datos" + sql.getMessage());
            sql.printStackTrace();
        }
    }

    /**
     * Retorna la fecha actual
     *
     * @param String fecha
   *
     */
    public String getFechaActual() {

        return Modelo.Utilidades.getFechaActual();
    }

    /**
     * Retorna la fecha actual
     *
     * @param String fecha
   *
     */
    public String getFechaHoraActual() {
        return Modelo.Utilidades.getFechaHoraActual();
    }

    /**
     * DEvuelve un vector con los nombres de los programas
     */
    public Vector getNombresProgramas() {
        Vector progs_;
        con = getConecta().getConexionSCCFesad();
        DaoPrograma dao = new DaoPrograma(con);
        progs_ = dao.getNombresProgramas();
        getConecta().cerrarConexion(con);
        return progs_;
    }

    /**
     * DEvuelve un vector con la lista de asingaturas
     */
    public Vector getAsignaturasConEstudiantes(String pNombrePrograma) {
        Vector asigs_;
        con = getConecta().getConexionSCCFesad();
        DaoAsignatura dao = new DaoAsignatura(con);
        asigs_ = dao.getAsignaturasConEstudiantes(pNombrePrograma);
        getConecta().cerrarConexion(con);
        return asigs_;
    }

    /**
     * DEvuelve un vector con la lista de asingaturas
     */
    public Parametro getParametros() {
        Parametro par_;
        con = getConecta().getConexionSCCFesad();
        DaoParametros dao = new DaoParametros(con);
        par_ = dao.getParametros();
        getConecta().cerrarConexion(con);
        return par_;
    }

    /**
     * Permite autenticar el usuario
     *
     */
    public Usuario autenticarUsuario(String pIdentificacion, String pClave) {
        //     System.out.println("Ingresó a fachada");

        Usuario usu_ = null;
        con = getConecta().getConexionSCCFesad();
        if (con == null) {
            return null;
        }
        DaoUsuario dao = new DaoUsuario(con);
        usu_ = dao.autenticarUsuario(pIdentificacion, pClave);
        getConecta().cerrarConexion(con);
        return usu_;
    }

    /**
     * Retorna el listado con las opciones del menú a desplegar a un usuario,
     * según el rol especificado
     *
     */
    public Vector getMenuRolUsuario(int pCodigoRol, boolean pTodasOpciones) {
        Vector menuR_;
        Usuario usu_ = null;
        con = getConecta().getConexionSCCFesad();
        DAOMenu daoMenu_ = new DAOMenu(con);
        menuR_ = daoMenu_.getMenuRolUsuario(pCodigoRol, pTodasOpciones);
        getConecta().cerrarConexion(con);
        return menuR_;
    }
}
