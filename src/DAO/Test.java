/*
 * Test.java
 *
 * Created on 21 de marzo de 2007, 08:48 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package DAO;

/**
 *
 * @author Administrador
 */
public class Test {
    
    /** Creates a new instance of Test */
    public Test() {
    }
    public static void main(String args[])
    {
        String fecha1_="5/12/06";
        String fecha2_= "07/11/3";
        String cf1_ = Modelo.Utilidades.convFechaMMYYaMMYYYY( fecha1_);
        System.out.println("convFechaMMYYaMMYYYY( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaMMYYaYYYYMM( fecha1_);
        System.out.println("convFechaMMYYaYYYYMM( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaMySQL( fecha1_);
        System.out.println("convFechaMySQL( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaYYYYMMDDaDDMMYYYY(fecha1_);
        System.out.println("convFechaYYYYMMDDaDDMMYYYY( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaaYYYYMMDD(fecha1_);
        System.out.println("convFechaaYYYYMMDD(( " + fecha1_ + " = " + cf1_ );
        fecha1_  =fecha2_;
        System.out.println("*************** cambio  **** " + fecha2_);
        cf1_ = Modelo.Utilidades.convFechaMMYYaMMYYYY( fecha1_);
        System.out.println("convFechaMMYYaMMYYYY( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaMMYYaYYYYMM( fecha1_);
        System.out.println("convFechaMMYYaYYYYMM( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaMySQL( fecha1_);
        System.out.println("convFechaMySQL( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaYYYYMMDDaDDMMYYYY(fecha1_);
        System.out.println("convFechaYYYYMMDDaDDMMYYYY( " + fecha1_ + " = " + cf1_ );
        cf1_ = Modelo.Utilidades.convFechaaYYYYMMDD(fecha1_);
        System.out.println("convFechaaYYYYMMDD(( " + fecha1_ + " = " + cf1_ );
        
    }
}
