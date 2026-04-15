/*
 * prueba.java
 *
 * Created on 26 de febrero de 2006, 15:22
 */

package Control;

import Modelo.Fachada;
import Modelo.*;
import java.io.*;
import java.net.*;

import javax.servlet.*;
import javax.servlet.http.*;

import java.util.Vector;
import java.util.StringTokenizer;
import java.util.Date;
import java.text.SimpleDateFormat;
// import the iText packages
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
/**
 *
 * @author usuario
 * @version
 */
public class prueba extends HttpServlet {
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
     
		System.out.println("TableSpacing");
		// step1
		Document document = new Document(PageSize.A4);
		try {
			// step2
			PdfWriter writer = PdfWriter.getInstance(document,
					new FileOutputStream("TableSpacing.pdf"));
			// step3
			document.open();
			// step4
			PdfPTable table = new PdfPTable(3);
			PdfPCell cell = new PdfPCell(new Paragraph("header with colspan 3"));
			cell.setColspan(3);
			table.addCell(cell);
			table.addCell("1.1");
			table.addCell("2.1");
			table.addCell("3.1");
			table.addCell("1.2");
			table.addCell("2.2");
			table.addCell("3.2");
			cell = new PdfPCell(new Paragraph("cell test1"));
			//cell.setBorderColor(new Color(255, 0, 0));
			table.addCell(cell);
			cell = new PdfPCell(new Paragraph("cell test2"));
			cell.setColspan(2);
			//cell.setBackgroundColor(new Color(0xC0, 0xC0, 0xC0));
			table.addCell(cell);
			table.setWidthPercentage(50);
			document.add(new Paragraph("We add 2 tables:"));
			document.add(table);
			document.add(table);
			document.add(new Paragraph("They are glued to eachother"));
			document.add(table);
			document.add(new Paragraph("This is not very nice. Turn to the next page to see how we solved this"));
			document.newPage();
			document.add(new Paragraph("We add 2 tables, but with a certain 'SpacingBefore':"));
			//table.setSpacingBefore(15f);
			document.add(table);
			document.add(table);
			document.add(new Paragraph("Unfortunately, there was no spacing after."));
		//	table.setSpacingAfter(15f);
			document.add(table);
			document.add(new Paragraph("This is much better, don't you think so?"));
		} catch (Exception de) {
			de.printStackTrace();
		}
		// step5
		document.close();
	//}
        //out.close();
    }
    
   
}
