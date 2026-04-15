/*
 * DAOMenu.java
 *
 * Created on 29 de enero de 2006, 09:43 PM
 *
 * To change this template, choose Tools | Options and locate the template under
 * the Source Creation and Management node. Right-click the template and choose
 * Open. You can then make changes to the template in the Source Editor.
 */

package DAO;

import Modelo.ListaMenu;
import java.util.Vector;
import java.util.Date;
import java.sql.*;
import Modelo.OpcionMenu;
/**
 *
 * @author Edgar Nelson
 */
public class DAOMenu {
    
    static Connection conexion_;
    /** Creates a new instance of DaoSede */
    public DAOMenu(Connection pConexion) {
          conexion_=pConexion;
    }

    public static Vector getMenuRolUsuario(int pCodigoRol, boolean pTodos) {

        Statement stmt_=null;
        ResultSet rset_ = null;
        String query_=null;
        Vector listaMenu_ = new Vector();
        Vector opcionesMenu_=null;
        OpcionMenu  oMenu_=null;
        String ultimoEncabezado_="";
        String encabezado_="";
        boolean esInicial_ =false;
        String filtroIniciales_=" ";
        try 
        {
            stmt_=conexion_.createStatement();
            if ( !pTodos )
                filtroIniciales_= " AND fs.es_inicial = 'S' ";
            query_ = "SELECT mh.codigo_menu, mp.codigo_menu codigo_padre, mp.nombre_menu as menu_principal, " +
                     "mh.nombre_menu as submenu, mh.codigo_privilegio, mp.orden_menu as orden_padre, " +
                     "mh.orden_menu, fs.nombre_forma, fs.es_inicial " +
                     "FROM menu_sistema mp, menu_sistema mh , privilegios_rol pr, " +
                           "privilegios_sistema ps, formas_sistema fs " +
                     "WHERE mp.codigo_menu=mh.codigo_padre AND pr.codigo_privilegio=" + 
                            "ps.codigo_privilegio AND 	ps.codigo_privilegio=" +
                            "mh.codigo_privilegio AND fs.codigo_menu=mh.codigo_menu AND " +
                            "pr.codigo_rol = " + pCodigoRol +  filtroIniciales_ +
                            "ORDER BY mp.orden_menu, mh.orden_menu";
         //   System.out.println("sql menu " + query_); 
            rset_=stmt_.executeQuery(query_);
            if(rset_!=null) 
            {
                //listaMenu_ = new Vector(15,5);
                while (rset_.next()) 
                {
                    encabezado_ = rset_.getString("menu_principal");
                    if ( ultimoEncabezado_.equals("") )
                    {
                        ultimoEncabezado_=encabezado_;
                        opcionesMenu_ = new Vector();
                    }    
                    if (!encabezado_.equals( ultimoEncabezado_)  )
                    {
                        listaMenu_.add( new ListaMenu(ultimoEncabezado_, opcionesMenu_) );
                        ultimoEncabezado_=encabezado_;
                        opcionesMenu_=new Vector();
                    }    
                        esInicial_ =  rset_.getString("Es_inicial").equals("S");
                        oMenu_ = new OpcionMenu( rset_.getString("submenu"),  
                                            rset_.getString("nombre_forma"), esInicial_);
                        opcionesMenu_.add( oMenu_ );
                       // System.out.println("opcion=" + oMenu_.getANombreOpcion() );
                 }
                    listaMenu_.add( new ListaMenu(ultimoEncabezado_, opcionesMenu_) );
                    opcionesMenu_=new Vector();
                    return listaMenu_;
            }
        }
        catch (SQLException sql) {
            System.out.println("Error consultando  datos" + sql.getMessage() );
            sql.printStackTrace();
        }
        finally {
            if(stmt_!=null) 
            {
                try 
                {
                    stmt_.close();      
                    conexion_.close();
                    
                }
                catch(SQLException sql) 
                {
                 
                    System.out.println("error catch cerrando stmt" +    sql.getMessage());
                }
            }
        }
        return null;
    }
    
}
