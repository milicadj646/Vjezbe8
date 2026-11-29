package java8;

import java.util.ArrayList;

public class IspitniTermin {
	private String nazivPredmeta;
	private String sifraTermina;
	private String datumVrijemeTermina;
	private String oznakaSale;
	private int brojPrijavljenihStudenata;
	
	public IspitniTermin() {
		this(null,null,null,null,0);
	}
	
	public IspitniTermin(String nazivPredmeta, String sifraTermina, String datumVrijemeTermina, String oznakaSale,
			int brojPrijavljenihStudenata) {
		this.nazivPredmeta = nazivPredmeta;
		this.sifraTermina = sifraTermina;
		this.datumVrijemeTermina = datumVrijemeTermina;
		this.oznakaSale = oznakaSale;
		this.brojPrijavljenihStudenata = brojPrijavljenihStudenata;
	}
	public String getNazivPredmeta() {
		return nazivPredmeta;
	}
	public void setNazivPredmeta(String nazivPredmeta) {
		this.nazivPredmeta = nazivPredmeta;
	}
	public String getSifraTermina() {
		return sifraTermina;
	}
	public void setSifraTermina(String sifraTermina) {
		this.sifraTermina = sifraTermina;
	}
	public String getDatumVrijemeTermina() {
		return datumVrijemeTermina;
	}
	public void setDatumVrijemeTermina(String datumVrijemeTermina) {
		this.datumVrijemeTermina = datumVrijemeTermina;
	}
	public String getOznakaSale() {
		return oznakaSale;
	}
	public void setOznakaSale(String oznakaSale) {
		this.oznakaSale = oznakaSale;
	}
	public int getBrojPrijavljenihStudenata() {
		return brojPrijavljenihStudenata;
	}
	public void setBrojPrijavljenihStudenata(int brojPrijavljenihStudenata) {
		this.brojPrijavljenihStudenata = brojPrijavljenihStudenata;
	}

	@Override
	public String toString() {
		return "IspitniTermin [nazivPredmeta=" + nazivPredmeta + ", sifraTermina=" + sifraTermina
				+ ", datumVrijemeTermina=" + datumVrijemeTermina + ", oznakaSale=" + oznakaSale
				+ ", brojPrijavljenihStudenata=" + brojPrijavljenihStudenata + "]";
	}
	
	public static String nadjiSalu(ArrayList<IspitniTermin> lista, String sifraTermina) {
		String out = " ";
		for(IspitniTermin z : lista) {
			if(z.getSifraTermina().equals(sifraTermina)) 
				return z.getOznakaSale();
		}
		return out;	
	}
	public static int nadjiBrojPrijavljenihStudenata(ArrayList<IspitniTermin> lista, String nazivPredmeta) {
		int out = 0;
		for(IspitniTermin z : lista) {
			if(z.getNazivPredmeta().equals(nazivPredmeta))
				out++;
		}
		return out;
	}
	
}
