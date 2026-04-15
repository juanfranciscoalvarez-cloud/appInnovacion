/*
 * Utilidades.java
 *
 * Created on 3 de enero de 2006, 14:50
 *
 */

package Modelo;
import java.util.*;
import java.sql.*;
import java.text.*;
//import java.util.Locale;

/**
 *
 * @author usuario
 */

/** 
 *  Clase para conversión de fechas - incluida enero 3 de 2006 el
 **/
public class Utilidades  {
//-------------------------------------------------------------------------------
// Functions for DEFAULT date format
// ANamedFormat = 0-7, where 0-4 same as VBScript
// 5 = "yyyy/mm/dd"
// 6 = "mm/dd/yyyy"
// 7 = "dd/mm/yyyy" 
final String EW_DATE_SEPARATOR = "/";
private static final char c[] = { '<', '>', '&', '\"'};
private static final String expansion[] = {"&lt;", "&gt;", "&amp;", "&quot;"};
private static Locale aLocale = new Locale("es","CO"); 

public static String Join(String[] aryString){
	String str = "";
	if (aryString == null || aryString.length == 0) return str;
	for (int i = 0; i < aryString.length; i++){
		str += aryString[i] + ",";
	}
	str = str.substring(0, str.length() -1);
	return str;
}
public static String HTMLEncode(String s) {
	if (s == null) return "";
	StringBuffer st = new StringBuffer();
	for (int i = 0; i < s.length(); i++) {
		boolean copy = true;
		char ch = s.charAt(i);
		for (int j = 0; j < c.length ; j++) {
			if (c[j]==ch) {
				st.append(expansion[j]);
				copy = false;
				break;
			}
		}
		if (copy) st.append(ch);
	}
	return st.toString();
}

private static boolean IsNumeric(Object s){
	try{
		Double.parseDouble((String) s);
		return true;
	}catch (Exception e) {
		return false;
	}
}

private static String GetDateFormatString(String dateFormat){
	String format = "";

	if (dateFormat.equals("USDATE")){format = "mm/dd/yyyy";}
	else if (dateFormat.equals("DATE")){format = "yyyy/mm/dd";}
	else if (dateFormat.equals("EURODATE")){format = "dd/mm/yyyy";}
  	return format;
}

private static boolean IsDate(String s, String dateFormat, Locale locale){
	if (s == null) return true;
	String format = "";
	DateFormat df = DateFormat.getInstance();
	if (dateFormat.equals("USDATE")){format = "MM/dd/yyyy";}
	else if (dateFormat.equals("DATE")){format = "yyyy/MM/dd";}
	else if (dateFormat.equals("EURODATE")){format = "dd/MM/yyyy";}

	try {
		if (format.length() > 0){
			df = new SimpleDateFormat(format, locale);
			((SimpleDateFormat) df).parse(s);
		}else{
			df.parse(s);
		}
		return true;
	}catch(ParseException e) {
		return false;
	}
}


private static String EW_FormatDateTime(Object ADate, int ANamedFormat,Locale locale){
	if (ADate == null) return "";
	if (! (ADate instanceof Timestamp)) return ADate.toString();
	SimpleDateFormat formatter;
	DateFormat dateformat;
	Timestamp ts = (Timestamp) ADate;
	String output = "";
	try{

		switch (ANamedFormat){
		case 0:
			dateformat = DateFormat.getDateTimeInstance(DateFormat.SHORT,DateFormat.DEFAULT,locale);
			output = dateformat.format(ts);
			break;
		case 1:
			dateformat = DateFormat.getDateInstance(DateFormat.LONG, locale);
			output = dateformat.format(ts);
			break;
		case 2:
			dateformat = DateFormat.getDateInstance(DateFormat.SHORT, locale);
			output = dateformat.format(ts);
			break;
		case 3:
			dateformat = DateFormat.getTimeInstance(DateFormat.DEFAULT, locale);
			output = dateformat.format(ts);
			break;
		case 4:
			formatter = new SimpleDateFormat("H:k:ss", locale);
			output = formatter.format(ts);
			break;
		case 5:
			formatter = new SimpleDateFormat("yyyy/MM/dd", locale);
			output = formatter.format(ts);
			break;
		case 6:
			formatter = new SimpleDateFormat("MM/dd/yyyy", locale);
			output = formatter.format(ts);
			break;
		case 7:
			formatter = new SimpleDateFormat("dd/MM/yyyy", locale);
			output = formatter.format(ts);
			break;
		default:
			dateformat = DateFormat.getDateTimeInstance(java.text.DateFormat.SHORT,java.text.DateFormat.DEFAULT,locale);
			output = dateformat.format(ts);
			break;
		}
	}catch (Exception e){
		output = "";
	}
	return output;
}
/**
 * Retorna la fecha y hora actual en formato de Mysql
 @return String yyyy-MM-dd HH:mm:ss
 **/
public static String getFechaHoraActual()
{
    java.util.Date ahora= new java.util.Date();
    SimpleDateFormat formatoahora= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    TimeZone zonaHoraria = TimeZone.getTimeZone("America/Bogota");
    formatoahora.setTimeZone(zonaHoraria);
    return formatoahora.format(ahora);
}
/**
 * REtorna la fecha y hora actual en formato de Mysql
 @return String dd/mm/yyyy
 **/
public static String getFechaActual()
{
    java.util.Date ahora= new java.util.Date();
    SimpleDateFormat formatoahora= new SimpleDateFormat("dd/MM/yyyy");
     return formatoahora.format(ahora);
}
/** 
 *  Retorna el año actual
 *
 **/
public static int getAnnoActual()
{
    String data_ = getFechaActual().substring(6,10);
    return Integer.parseInt(data_);
}
public static int getMesActual()
{
    String data_ = getFechaActual().substring(3,5);
    return Integer.parseInt(data_);
}
public static int getDiaActual()
{
    String data_ = getFechaActual().substring(0,2);
    return Integer.parseInt(data_);
}
/** 
 *  Retorna el año actual
 @param pFecha  La fecha debe estar en formato dd/mm/yyyy
 **/
public static int getAnnoFecha(String pFecha)
{
    String data_ = pFecha.substring(6,10);
    return Integer.parseInt(data_);
}
/** 
 *  Retorna el mes, de la fecha especificada
 @param pFecha  La fecha debe estar en formato dd/mm/yyyy
 **/
public static int getMesFecha(String pFecha)
{
    String data_ = pFecha.substring(3,4);
    return Integer.parseInt(data_);
}
/**
 *  Con base en el número del mes, devuelve el nombre
 @param int pNumeroMes
 **/
public static String getNombreMes(int pNumeroMes)
{
    String mes_="";
    switch (pNumeroMes)
    {
        case 1: mes_="Enero"; break;
        case 2: mes_="Febrero"; break;
        case 3: mes_="Marzo"; break;
        case 4: mes_="Abril"; break;
        case 5: mes_="Mayo"; break;
        case 6: mes_="Junio"; break;
        case 7: mes_="Julio"; break;
        case 8: mes_="Agosto"; break;
        case 9: mes_="Septiembre"; break;
        case 10: mes_="Octubre"; break;
        case 11: mes_="Noviembre"; break;
        case 12: mes_="Diciembre"; break;
        
        
    }
    return mes_;
}
/** 
 *  Retorna el dia, de la fecha especificada
 @param pFecha  La fecha debe estar en formato dd/mm/yyyy
 **/
public static int getDiaFecha(String pFecha)
{
    String data_ = pFecha.substring(0,1);
    return Integer.parseInt(data_);
}
/**
 *  Convierte fechas en formato dd/mm/yy
 *  a formato yyyy/mm/dddd para MYSQL
 @param String fecha en formato dd/mm/yyyy
 @return String fecha en formato yyyy-mm-dd
 **/
public static String convFechaMMYYaYYYYMM( String pFecha )
{
        int pos_, diaF_,mesF_, annoF_,posF_;
        String mes_="0",dia_="0",result_;
   //     System.out.println("fecha en funcion convFechaYYaYYYY=" + pFecha);
        try
        {
            pos_=pFecha.indexOf("/");
            diaF_= Integer.parseInt(pFecha.substring(0,pos_));
            posF_=pFecha.indexOf("/",pos_+1);
            mesF_ = Integer.parseInt( pFecha.substring(pos_+1,posF_) );
            annoF_ = Integer.parseInt( pFecha.substring(posF_+1, pFecha.length()) );
            //el año debe convertirse a 4 digitos para fijar el calendario
            if (annoF_>0 && annoF_<31)//hasta el 2030
                annoF_= 2000+annoF_;
            else 
                if (annoF_<100)
                    annoF_=1900+annoF_;
            if (mesF_<10)
                mes_= mes_ + mesF_;
            else 
                mes_ = "" + mesF_;
            if (diaF_<10)
                dia_ = dia_ + diaF_;
            else
                dia_ = "" + diaF_;
            result_ = annoF_ + "/" + mes_ + "/" + dia_;
        }
        catch (Exception exc_)
        {
            result_ = "2006/01/01";
            System.out.println("No se pudo convertir la fecha "   + pFecha + " retorna "+ result_);
        }
        
     //   System.out.println("la fecha en formato yyyy/mm/dd = " + result_);
        return result_;
}
/**
 *  Convierte fechas en formato dd/mm/yy
 *  a formato dd/mm/yyyy para MYSQL
 @param Fecha en formato dd/mm/yy
 @return String Fecha en formato dd/mm/yyyy
 **/
public static String convFechaMMYYaMMYYYY( String pFecha )
{
        int pos_, diaF_,mesF_, annoF_,posF_;
        String mes_="0",dia_="0",result_;
   //     System.out.println("fecha en funcion convFechaYYaYYYY=" + pFecha);
        try
        {
            pos_=pFecha.indexOf("/");
            diaF_= Integer.parseInt(pFecha.substring(0,pos_));
            posF_=pFecha.indexOf("/",pos_+1);
            mesF_ = Integer.parseInt( pFecha.substring(pos_+1,posF_) );
            annoF_ = Integer.parseInt( pFecha.substring(posF_+1, pFecha.length()) );
            //el año debe convertirse a 4 digitos para fijar el calendario
            if (annoF_>0 && annoF_<31)//hasta el 2030
                annoF_= 2000+annoF_;
            else 
                if (annoF_<100)
                annoF_=1900+annoF_;
            if (mesF_<10)
                mes_= mes_ + mesF_;
            else 
                mes_ = "" + mesF_;
            if (diaF_<10)
                dia_ = dia_ + diaF_;
            else
                dia_ = "" + diaF_;
            result_ =  dia_ + "/" + mes_ + "/" + annoF_  ;
        }
        catch (Exception exc_)
        {
            result_ = "01/01/2006";
            System.out.println("No se pudo convertir la fecha "   + pFecha + " retorna "+ result_);
        }
        
     //   System.out.println("la fecha en formato yyyy/mm/dd = " + result_);
        return result_;
}
/**
 *  Convierte fechas en formato yyyy-mm-dddd 
 *  a formato  dd/mm/yyyy para MYSQL
 @param Fecha en formato yyyy-mm-dd 
 @return String Fecha en formato dd/mm/yy
 **/
public static String convFechaYYYYMMDDaDDMMYYYY( String pFecha )
{
        int pos_, diaF_,mesF_, annoF_,posF_;
        String mes_="0",dia_="0",result_;
   //     System.out.println("fecha en funcion convFechaYYaYYYY=" + pFecha);
        try
        {
            pos_=pFecha.indexOf("-");
            annoF_= Integer.parseInt(pFecha.substring(0,pos_));
            posF_=pFecha.indexOf("-",pos_+1);
            mesF_ = Integer.parseInt( pFecha.substring(pos_+1,posF_) );
            diaF_ = Integer.parseInt( pFecha.substring(posF_+1, pFecha.length()) );
            //el año debe convertirse a 4 digitos para fijar el calendario
            if (annoF_>0 && annoF_<31)//hasta el 2030
                annoF_= 2000+annoF_;
            else 
                if (annoF_<100)
                annoF_=1900+annoF_;
            if (mesF_<10)
                mes_= mes_ + mesF_;
            else 
                mes_ = "" + mesF_;
            if (diaF_<10)
                dia_ = dia_ + diaF_;
            else
                dia_ = "" + diaF_;
            result_ =  dia_ + "/" + mes_ + "/" + annoF_  ;
        }
        catch (Exception exc_)
        {
            result_ = "01/01/2006";
            System.out.println("No se pudo convertir la fecha "   + pFecha + " retorna "+ result_ + 
                    "- error " +  exc_.getMessage());
        }
        
     //   System.out.println("la fecha en formato yyyy/mm/dd = " + result_);
        return result_;
}

/**
 *  Convierte fechas en formato dd/mm/yyyy
 *  a formato yyyy-mm-dddd hh:mm:ss para MYSQL
 @param String Fecha en formato dd/mm/yyyy
 @return String fecha en formato yyyy-mm-dddd hh:mm:ss
 **/
public static String convFechaMySQL( String pFecha )
{
  //  System.out.println("fecha=Conv?=" + pFecha);
   Object fecha_;
   String result_ ;
   try
    {
       fecha_=   EW_UnFormatDateTime( pFecha, "EURODATE", aLocale);
        result_ = fecha_.toString();
   }catch (Exception exc_)
   {
       System.out.println("no se pudo convertir " + pFecha + " a fecha conFechaMySQL");
       result_ = pFecha;
   }
 //  System.out.println("convFechaMySQL fecha inicial " + pFecha + " modificada=" + result_ );
   return result_;
}  
/**
 *  Convierte fechas en formato yyyy/mm/dddd 
 *  a formato  dd/mm/yyyy para MYSQL
 @param Fecha en formato dd/mm/yy
 @return String Fecha en formato yyyy/mm/dd 
 **/
public static String convFechaaYYYYMMDD( String pFecha )
{
        int pos_, diaF_,mesF_, annoF_,posF_;
        String mes_="0",dia_="0",result_;
        String separador_="/";
   //     System.out.println("fecha en funcion convFechaYYaYYYY=" + pFecha);
        try
        {
            pos_=pFecha.indexOf(separador_);
            if (pos_<1)
                separador_="-";
            pos_=pFecha.indexOf(separador_);                        
            diaF_= Integer.parseInt(pFecha.substring(0,pos_));
            posF_=pFecha.indexOf(separador_,pos_+1);
            mesF_ = Integer.parseInt( pFecha.substring(pos_+1,posF_) );
            annoF_ = Integer.parseInt( pFecha.substring(posF_+1, pFecha.length()) );
            //el año debe convertirse a 4 digitos para fijar el calendario
            if (annoF_>0 && annoF_<31)//hasta el 2030
                annoF_= 2000+annoF_;
            else 
                if (annoF_<100)
                annoF_=1900+annoF_;
            if (mesF_<10)
                mes_= mes_ + mesF_;
            else 
                mes_ = "" + mesF_;
            if (diaF_<10)
                dia_ = dia_ + diaF_;
            else
                dia_ = "" + diaF_;
            result_ =   annoF_  + "/" + mes_ + "/" + dia_;
        }
        catch (Exception exc_)
        {
            result_ = "2006/01/01";
            System.out.println("No se pudo convertir la fecha "   + pFecha + " retorna "+ result_);
        }
        
     //     System.out.println("convFechaaYYYYMMDD fecha inicial " + pFecha + " modificada=" + result_ );
        return result_;
}
private static java.sql.Timestamp EW_UnFormatDateTime(
                    String ADate,String dateFormat, java.util.Locale locale){
	if (ADate == null) return null;
	DateFormat df = DateFormat.getInstance();
	String format = "";
	ADate = ADate.trim().replaceAll("  ", " ");

	String [] arDateTime = ADate.split(" ");
	if (arDateTime.length == 0) {
		return null;
	}
	if (dateFormat.equals("USDATE")){format = "MM/dd/yyyy";}
	else if (dateFormat.equals("DATE")){format = "yyyy/MM/dd";}
	else if (dateFormat.equals("EURODATE")){format = "dd/MM/yyyy";}

	try{

		if (format.length() > 0) {
			df = new SimpleDateFormat(format, locale);
			return new java.sql.Timestamp(((SimpleDateFormat) df).parse(ADate).getTime());
		}else{
			return new java.sql.Timestamp(df.parse(ADate).getTime());
		}
	}catch (Exception e){
		return null;
	}
}

private static String EW_FormatCurrency(Object obj, int numDigitsAfterDecimal, int includeLeadingDigit,
														int useParensForNegativeNumbers, int groupDigits, Locale locale){
	double value = 0;
	try {
		value = Double.parseDouble((String)obj);
	}catch (Exception e){
		return (String) obj;
	}
	DecimalFormat formatter = (DecimalFormat) DecimalFormat.getCurrencyInstance(locale);
	String pattern = "";

	//formatter.setPositivePrefix("\u00A4\u00A4");
	//formatter.setNegativePrefix("\u00A4\u00A4");

	if (includeLeadingDigit != 0) { pattern = "\u00A40";}else{ pattern = "\u00A4#";}
	if (numDigitsAfterDecimal > 0){
		pattern += ".";
		for (int i = 0; i < numDigitsAfterDecimal; i++){
			pattern += "0";
		}
	}
	if (useParensForNegativeNumbers != 0) {pattern += ";(" + pattern + ")";}
	formatter.applyPattern(pattern);
	if (groupDigits != 0){
		formatter.setGroupingUsed(true);
		formatter.setGroupingSize(3);
	}
	try {
		return formatter.format(value);
	}catch (Exception e){
		return (String) obj;
	}
}

private static String EW_FormatNumber(Object obj, int numDigitsAfterDecimal, int includeLeadingDigit,
														int useParensForNegativeNumbers, int groupDigits, Locale locale){
	double value = 0;
	try {
		value = Double.parseDouble((String)obj);
	}catch (Exception e){
		return (String) obj;
	}
	DecimalFormat formatter = (DecimalFormat) DecimalFormat.getNumberInstance(locale);
	String pattern = "";
	if (includeLeadingDigit != 0) { pattern = "0";}else{ pattern = "#";}
	if (numDigitsAfterDecimal > 0){
		pattern += ".";
		for (int i = 0; i < numDigitsAfterDecimal; i++){
			pattern += "0";
		}
	}
	if (useParensForNegativeNumbers != 0) {pattern += ";(" + pattern + ")";}
	formatter.applyPattern(pattern);
	if (groupDigits != 0){
		formatter.setGroupingUsed(true);
		formatter.setGroupingSize(3);
	}
	try {
		return formatter.format(value);
	}catch (Exception e) {
		return (String) obj;
	}
}

private static String EW_FormatPercent(Object obj, int numDigitsAfterDecimal, int includeLeadingDigit,
														int useParensForNegativeNumbers, int groupDigits, Locale locale){
	double value = 0;
	try {
		value = Double.parseDouble((String)obj);
	}catch (Exception e){
		return (String) obj;
	}
	DecimalFormat formatter = (DecimalFormat) DecimalFormat.getPercentInstance(locale);
	String pattern = "";
	if (includeLeadingDigit != 0) { pattern = "0";}else{ pattern = "#";}
	if (numDigitsAfterDecimal > 0){
		pattern += ".";
		for (int i = 0; i < numDigitsAfterDecimal; i++){
			pattern += "0";
		}
	}
	pattern += "%";
	if (useParensForNegativeNumbers != 0) {pattern += ";(" + pattern + ")";}
	formatter.applyPattern(pattern);
	if (groupDigits != 0){
		formatter.setGroupingUsed(true);
		formatter.setGroupingSize(3);
	}
	try {
		return formatter.format(value);
	}catch (Exception e) {
		return (String) obj;
	}
    }
    

    public static long  convertirLong(String pNum)
    {
        long num_=0;
        try 
        {
            num_ = Long.parseLong( pNum);
        }
        catch (Exception exc_)
        {
        }
 //System       System.out.println("parametro=" + pNum + " res=" + num_);
        return num_;
    }
    public static int  convertirInt(String pNum)
    {
        int num_=0;
        try 
        {
            num_ = Integer.parseInt( pNum);
        }
        catch (Exception exc_)
        {
        }
        return num_;
    }
    /**
     *  Devuelve el día de la semana, según el número de día dado
     @param pNumDia int
     *
     **/
    public static String getDiaSemana(String pNumDia)
    {
        int numDia_=Integer.parseInt(pNumDia);
        String dia_="DOMINGO";
        switch (numDia_)
        {
            case 1: dia_="LUNES"; break;
            case 2: dia_="MARTES"; break;
            case 3: dia_="MIERCOLES"; break;
            case 4: dia_="JUEVES"; break;
            case 5: dia_="VIERNES"; break;
            case 6: dia_="SABADO"; break;
        }
        return dia_;
    }
    /**
     *  Devuelve un número en formato 00
     @param int Número a convertir
     @return String Cadena en formato 00
     **/
    public static String formato00(int pNum)
    {
        String result_= (pNum<10?"0":"")+ pNum;
        return result_;
    }
    /**
     *  Devuelve un número en formato 00
     @param long Número a convertir
     @return String Cadena en formato 00
     **/
    public static String formato00(long pNum)
    {
        String result_= (pNum<10?"0":"")+ pNum;
        return result_;
    }
    /**
    
     @param pDia int
     *
     **/
    public static int getNumeroDia(String pDia)
    {
        String dia_= pDia.toUpperCase();
        int numDia_=1;
        if (dia_.equals("MARTES") )
            numDia_ = 2;
        else if  (dia_.equals("MIERCOLES") )
            numDia_ = 3;
        else if  (dia_.equals("JUEVES") )
            numDia_ = 4;
        else if  (dia_.equals("VIERNES") )
            numDia_ = 5;
        else if  (dia_.equals("SABADO") )
            numDia_ = 6;
        else if  (dia_.equals("DOMINGO") )
            numDia_ = 7;
        return numDia_;
    }
    /**
     * Convierte el valor en el formato de moneda 
     @param long pValor
     @return String
     **/
    public static String convertirFormatoPesos(long pValor)
    {
          NumberFormat nf_ = NumberFormat.getCurrencyInstance(Locale.US);
          nf_.setMaximumFractionDigits(0);
         return  nf_.format(pValor);
    }
    public static String pasarMayusInicial(String pPalabra)
    {
        String t1, t2,t3,t4,t5,t6;
        int n1,n2=0,n3,n4,n5,n6=0;
        t1=pPalabra;
        if (t1.length()<4)
        {    
            t3=t1.toLowerCase();
        }    
        else
        {    
            n1=t1.indexOf(" ");
            if (n1>0)
                t2=t1.substring(0,n1);
            else
                t2=t1;
            t3=t2.substring(0,1).toUpperCase();
            n2=t2.length();
            t3+=t2.substring(1,t2.length()).toLowerCase();
            if (t3.length()<4)
            {
                t3=t3.toLowerCase();
            }
        }   
      //  System.out.println(t3);
        if ( t3.length()==pPalabra.length())
            return t3;
        else
        return t3 + " "+ pasarMayusInicial(pPalabra.substring(n2+1,pPalabra.length()));
    }
  /*  public static void main(String args[])
    {
        System.out.println(Utilidades.pasarMayusInicial("EDGAR NELSON LOPEZ LOPEZ")+"-");
        System.out.println(Utilidades.pasarMayusInicial("MARIA DE LOS ANGELES GUTIERREZ DE LAS MERCEDES Y BALLONA")+"-");
    }
     
     */
}