package trecaNedelja;

public class Zaposleni {
	
	private String ime;
	private String prezime;
	private int godineStaza;
	private double plata;
	
	
	public Zaposleni(String ime, String prezime, int godineStaza, int plata) {
		this.ime = ime;
		this.prezime = prezime;
		this.godineStaza = godineStaza;
		this.plata = plata;
	}


	public String getIme() {
		return ime;
	}


	public void setIme(String ime) {
		this.ime = ime;
	}


	public String getPrezime() {
		return prezime;
	}


	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}


	public int getGodineStaza() {
		return godineStaza;
	}


	public void setGodineStaza(int godineStaza) {
		if(godineStaza<0) {
			System.out.println("Ne mogu da placam da radim");
		this.godineStaza=0;
		}else {
			System.out.println("Sve je kako treba");
		}
		this.godineStaza = godineStaza;
	}


	public int getPlata() {
		return plata;
	}


	public void setPlata(int plata) {
		this.plata = plata;
	}
	
	public void ispisivanje() {
		System.out.println("Ime:" + this.ime + ",Prezime:" + this.prezime + ",godine staza:" + this.godineStaza);
	}
	
	public void manjaOd800() {
		if(this.plata<800 && this.godineStaza >= 10 ) {
		double staraPlata = this.plata;
		double novaPlata = staraPlata * 1.06;
	}else {
		System.out.println("Ne ispunjava uslov");
	}
	}
		
		public static void main(String[] args) {
		
		Zaposleni z1 = new Zaposleni("Nikolina","Nikolic",10 , 1200);
		Zaposleni z2 = new Zaposleni("Luka","Lakovic",4 , 900);
		Zaposleni z3 = new Zaposleni("Srdjan","Lalovic",7 , 900);
		
		z1.ispisivanje();
		z2.manjaOd800();
		
		
		}
	
		
		
	}
	


