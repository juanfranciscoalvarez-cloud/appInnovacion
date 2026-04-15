/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import Modelo.*;
import java.sql.*;
import java.util.*;
import java.sql.Connection;

/**
 *
 * @author elopez
 */
public class DaoMoodle {

    Connection conexion;

    /**
     * Creates a new instance of DaoSede
     */
    public DaoMoodle(Connection pConexion) {
        conexion = pConexion;
    }

    /**
     * Solicita el listado de profesores sin repetir
     *
     * @param pPrograma
     * @param pNroAsignatura
     * @return
     */
    public ArrayList getInfoGruposCursoMoodle(String pIdCurso) {
        Statement stmt_ = null;
        ResultSet rset_ = null;
        String query = null;
        ArrayList lista_ = new ArrayList();
        String filtro = "";
        MoodleInfo moodleInfo_ = null;
        if (pIdCurso == null) {
            return new ArrayList();
        }
        filtro = " WHERE courseid='" + pIdCurso + "'";
        try {
            stmt_ = conexion.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
            query = " select * from v_info_curso_grupos " + filtro + " ORDER BY nombre_grupo, profesor ";
            System.out.println(query);
            rset_ = stmt_.executeQuery(query);
            while (rset_.next()) {
                /* (String pNombreCurso, String pNombreCorto, String pIdCurso,
                 * String pGrupo, String pEstudiantes, String pProfesor, 
                 * String pRol, String pCorreo)*/
                moodleInfo_ = new MoodleInfo(rset_.getString("fullname"),
                        rset_.getString("shortname"), pIdCurso,
                        rset_.getString("nombre_grupo"),
                        rset_.getString("estudiantes"),
                        rset_.getString("profesor"), rset_.getString("rol"),
                        rset_.getString("email"));
                lista_.add(moodleInfo_);
            }
        } catch (SQLException sql) {
            //     System.out.println("Error consultando datos" + sql.getMessage() );
            sql.printStackTrace();
        } finally {
            if (stmt_ != null) {
                try {
                    stmt_.close();
                    conexion.close();
                } catch (SQLException sql) {
                    sql.getMessage();
                    System.out.println("error catch cerrando stmt");
                }
            }
        }
        System.out.println("La lsita devuelve " + lista_.size() + " elementos");
        return lista_;
    }

    /**
     * Solicita el listado de profesores sin repetir
     *
     * @param pPrograma
     * @param pNroAsignatura
     * @return
     */
    public ArrayList getInfoGruposYEstudiantesCursoMoodle(String pIdCurso) {
        Statement stmt_ = null;
        ResultSet rset_ = null;
        String query = null;
        ArrayList lista_ = new ArrayList();
        String filtro = "";
        MoodleInfo moodleInfo_ = null;
        ArrayList registro, altemp1, altemp2;
        int estGrupo = 0;
        if (pIdCurso == null) {
            return new ArrayList();
        }
        filtro = " WHERE courseid='" + pIdCurso + "'";
        try {
            stmt_ = conexion.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
            query = " SELECT DISTINCT u.id,  u.username,u.firstname,u.lastname,e.id enrolid,ue.id ueid , ra.roleid, e.courseid, gr.name groupname,  cu.fullname "
                    + "              FROM   user_enrolments ue, moodle_distancia_s2_2015.user u ,enrol e, role_assignments ra, groups gr, course cu "
                    + "              WHERE  e.courseid=" + pIdCurso
                    + "              AND    e.id=ue.enrolid "
                    + "              AND    ue.userid=u.id  "
                    + "              AND u.deleted=0 "
                    + "              AND    u.id "
                    + "              AND ra.userid = u.id "
                    + "	AND  gr.courseid=e.courseid "
                    + "	AND  cu.id=e.courseid "
                    + "ORDER BY groupname, roleid desc";
            System.out.println("datos curso y est: " + query);
            rset_ = stmt_.executeQuery(query);
            String grupoActual = "";
            altemp2 = new ArrayList();
            altemp2.add("NOMBRE DEL CURSO");
            altemp2.add("DOCENTE");
            altemp2.add("GRUPO");
            altemp2.add("CORREO ELECTRÓNICO");
            altemp2.add("ROL");
            altemp2.add("ESTUDIANTES");
            while (rset_.next()) {
                /* (String pNombreCurso, String pNombreCorto, String pIdCurso,
                 * String pGrupo, String pEstudiantes, String pProfesor, 
                 * String pRol, String pCorreo)*/
                if (!grupoActual.equals(rset_.getString("groupname"))) {
                    grupoActual = rset_.getString("groupname");
                    estGrupo = 0;
                } else if (rset_.getString("roleid").equals("3")) // si es editor
                {
                    registro = new ArrayList();
                    registro.add(rset_.getString("fullname"));
                    registro.add(rset_.getString("lastname") + " " + rset_.getString("firstname"));
                    registro.add(rset_.getString("groupname"));
                    registro.add(rset_.getString("username") + "@uptc.edu.co");
                    registro.add("Editor del Curso");
                    registro.add("" + estGrupo);
                    lista_.add(registro);
                } else if (rset_.getString("roleid").equals("4")) // si es tutor no editor
                {
                    altemp1 = new ArrayList();
                    altemp1.add(rset_.getString("fullname"));
                    altemp1.add(rset_.getString("lastname") + " " + rset_.getString("firstname"));
                    altemp1.add(rset_.getString("groupname"));
                    altemp1.add(rset_.getString("username") + "@uptc.edu.co");
                    altemp1.add("Tutor no Editor");
                    altemp1.add("" + estGrupo);
                    lista_.add(altemp1);
                } else {
                    estGrupo++;
                }

            }
        } catch (SQLException sql) {
            //     System.out.println("Error consultando datos" + sql.getMessage() );
            sql.printStackTrace();
        } finally {
            if (stmt_ != null) {
                try {
                    stmt_.close();
                    conexion.close();
                } catch (SQLException sql) {
                    sql.getMessage();
                    System.out.println("error catch cerrando stmt");
                }
            }
        }
        System.out.println("La lsita devuelve " + lista_.size() + " elementos");
        return lista_;
    }

    /*  Devuelve el listado de cursos de moodle
     * 
     */
    public ArrayList<CursoMoodle> getCursoMoodle() {
        ArrayList<CursoMoodle> lista_ = new ArrayList<CursoMoodle>();
        Statement stmt_ = null;
        ResultSet rset_ = null;
        String query = null;
        String filtro = "";
        CursoMoodle cursoMoodle_ = null;
        filtro = " ORDER BY fullname ";
        try {

            stmt_ = conexion.createStatement(); //eror enl
            stmt_.executeQuery("SET NAMES 'UTF8'");
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
            query = " select * from course " + filtro + " ";
            //      System.out.println(query);
            rset_ = stmt_.executeQuery(query);
            while (rset_.next()) {
                /* (String pNombreCurso, String pNombreCorto, String pIdCurso,
                 * String pGrupo, String pEstudiantes, String pProfesor, 
                 * String pRol, String pCorreo)*/
                cursoMoodle_ = new CursoMoodle(rset_.getString("id"),
                        rset_.getString("fullname"),
                        rset_.getString("shortname"));
                lista_.add(cursoMoodle_);
            }
        } catch (SQLException sql) {
            System.out.println("Error consultando datos getCursosMoodle  DaoMoodle" + sql.getMessage());
            sql.printStackTrace();
        } finally {
            if (stmt_ != null) {
                try {
                    stmt_.close();
                    conexion.close();
                } catch (SQLException sql) {
                    sql.getMessage();
                    System.out.println("error catch cerrando stmt");
                }
            }
            //       return lista_;
        }

        return lista_;
    }

    /*  Devuelve el listado de cursos de moodle
     * 
     */
    public CursoMoodle getInfoCursoMoodle(String idCurso) {
        ArrayList<CursoMoodle> lista_ = new ArrayList<CursoMoodle>();
        Statement stmt_ = null;
        ResultSet rset_ = null;
        String query = null;
        String filtro = "";
        CursoMoodle cursoMoodle_ = null;
        filtro = " WHERE id='" + idCurso + "'";
        try {
            stmt_ = conexion.createStatement();
            //DATE_FORMAT(C.VIGENCIA_INICIAL,'%d/%m/%Y')
            query = " select * from course " + filtro + " ";
            //      System.out.println(query);
            rset_ = stmt_.executeQuery(query);
            while (rset_.next()) {
                /* (String pNombreCurso, String pNombreCorto, String pIdCurso,
                 * String pGrupo, String pEstudiantes, String pProfesor, 
                 * String pRol, String pCorreo)*/
                cursoMoodle_ = new CursoMoodle(rset_.getString("id"),
                        rset_.getString("fullname"),
                        rset_.getString("shortname"));
            }
        } catch (SQLException sql) {
            //     System.out.println("Error consultando datos" + sql.getMessage() );
            sql.printStackTrace();
        } finally {
            if (stmt_ != null) {
                try {
                    stmt_.close();
                    //      conexion.close();
                } catch (SQLException sql) {
                    sql.getMessage();
                    System.out.println("error catch cerrando stmt");
                }
            }
        }

        return cursoMoodle_;
    }

}
