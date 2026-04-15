/*
 * UtilidadesReporte.java
 *
 * Created on 4 de julio de 2007, 09:21 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Control;
import Modelo.*;
import java.io.*;
import java.net.*;
import javax.management.modelmbean.ModelMBean;

import javax.servlet.*;
import javax.servlet.http.*;

import java.util.Vector;
import java.util.StringTokenizer;
import java.util.Date;
import java.text.SimpleDateFormat;
// import the iText packages
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.text.*;
import Modelo.Fachada;
import javax.swing.border.Border;
/**
 *
 * @author Edgar Nelson
 */
public class UtilidadesReporte {
    
    /** Creates a new instance of UtilidadesReporte */
    public UtilidadesReporte() {
    }
    /**
     *  Crea una nueva celda con el texto especifcado centrado
     @param Table
     @param String   Texto a incluir
     @param boolean  Indica si debe mostrarse en negrilla
     @param boolean  Con Borde
     **/
    public static Table createCellHelvetica10(Table pTable, String pTexto, boolean pNegrilla, boolean pConBorde)
    {
        return UtilidadesReporte.createCellHelvetica10( pTable,pTexto,Cell.ALIGN_CENTER,0,pNegrilla, pConBorde);
    }
     /**
     *  Crea una nueva celda con el texto especifcado centrado
     @param Table
     @param String   Texto a incluir
     @param int      Indica la alineación
     @param boolean  Indica si debe mostrarse en negrilla
     @param boolean  Con Borde
     **/
     public static Table createCellHelvetica10(Table pTable, String pTexto, int pAlineacion,  boolean pNegrilla, boolean pConBorde)
    {
           return UtilidadesReporte.createCellHelvetica10( pTable,pTexto,pAlineacion,1,pNegrilla, pConBorde);
     }
     /**
     *  Crea una nueva celda con el texto especifcado centrado
     @param Table
     @param String   Texto a incluir
     @param int      Indica la alineación
     @param boolean  Indica si debe mostrarse en negrilla
     @param boolean  Con Borde
     **/
     public static Table createCellHelvetica10(Table pTable, String pTexto, int pAlineacion, int pColumnas, boolean pNegrilla, boolean pConBorde)
    {   
        Table table_=null;
        try
        {
            int tipoLetra_=Font.BOLD;
            java.awt.Color whiteColor_ = new java.awt.Color(255,255,255,100);
            if (!pNegrilla)
                tipoLetra_=Font.NORMAL;
            Cell cell_ = new Cell(new Phrase(pTexto,FontFactory.getFont(FontFactory.HELVETICA, 10, tipoLetra_)));
            if ( pAlineacion==0)
                pAlineacion=Cell.ALIGN_RIGHT;
            if (pColumnas>1)
                cell_.setColspan(pColumnas);
            cell_.setHorizontalAlignment(pAlineacion);//Cell.ALIGN_RIGHT
            if ( pConBorde)
            {    
//                cell_.setBorderColor(whiteColor_);
                cell_.setBorderWidth(1);
                cell_.setGrayFill(1);
            }    
            else
            {
                cell_.setBorderColor(whiteColor_);
                cell_.setBorderWidth(0);
                cell_.setGrayFill(0);
            }     
            table_ = pTable;
            table_.addCell(cell_);
        }catch (Exception exc_)
        {
            System.out.println("Error para dar formato al texto "  + pTexto + " mensaje:" + exc_.getMessage());
            table_=pTable;
        }
            return table_;
    }
  
}
