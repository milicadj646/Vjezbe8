package java8;

public class Zadatak2 {
	
	public static String konvertujVrijeme(String vrijeme, String format, String zamijeniFormat) {
		int iSat = format.indexOf("HH");
		int iMin = format.indexOf("MM");
		int iSek = format.indexOf("SS");
		
		String sati = vrijeme.substring(iSat, iSat +2);
		String minuti = vrijeme.substring(iMin, iMin +2);
		String sekunde = vrijeme.substring(iSek, iSek + 2);
		
		String rezultat = zamijeniFormat;
		
		rezultat = rezultat.replace("HH", sati);
		rezultat = rezultat.replace("MM", minuti);
		rezultat = rezultat.replace("SS", sekunde);
		
		return rezultat;
		
	}
	
	public static String kovertujDatum(String datum, String format, String zamijeniFormat) {
		int iGod = format.indexOf("YYYY");
		int iMj = format.indexOf("MM");
		int iDan = format.indexOf("DD");
		
		String godina = datum.substring(iGod, iGod + 4);
		String mjesec = datum.substring(iMj, iMj + 2);
		String dan = datum.substring(iDan, iDan + 2);
		
		String rezultat = zamijeniFormat;
		
		rezultat = rezultat.replace("YYYY", godina);
		rezultat = rezultat.replace("MM", mjesec);
		rezultat = rezultat.replace("DD", dan);
		
		return rezultat;
	}
	
	public static void main(String[] args) {
		
		String r = konvertujVrijeme("12:20:23", "HH:MM:SS", "HHh-MMmin");
		System.out.println(r);
		
		/*String r = konvertujDatum();
		System.out.println(r);*/

	}

}
