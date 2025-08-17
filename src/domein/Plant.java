package domein;

import common.SoortCode;
import utils.StringUtils;
import utils.IntUtils;

public class Plant 
{
	private final String naam;
	private char soortCode;
	private int hoogteInCm;
	private int aantalInVoorraad;
	private double prijsInEuro;
	
	private final int MIN_HOOGTE = 0;
	private final int MAX_HOOGTE = 400;
	private final int BTW_PERCENTAGE = 21;
	
	public Plant(String naam, char soortCode) {
		// TODO Auto-generated constructor stub
		this(naam,soortCode,100,0,0);
	}
	
	
	public Plant(String naam,char soortCode,int hoogteInCm, double prijsInEuro,int AantalInvoorraad) {
		// TODO Auto-generated constructor stub
		controleerNaam(naam);
		this.naam = naam;
		setSoort(soortCode);
		setHoogteInCm(hoogteInCm);
		setPrijsInEuro(prijsInEuro);
		setAantalInVoorraad(AantalInvoorraad);
	}
	
	
	public String getNaam() {
		return naam;
	}
	public char getSoortCode() {
		return soortCode;
	}
	public int getHoogteInCm() {
		return hoogteInCm;
	}
	public int getBTW_PERCENTAGE() {
		return BTW_PERCENTAGE;
	}
	
	public int getAantalInVoorraad() {
		return aantalInVoorraad;
	}
	public final void setAantalInVoorraad(int aantalInVoorraad) {
		if(IntUtils.isIntBelowRange(aantalInVoorraad)) {
			throw new IllegalArgumentException(" voorraad moet positief zijn");
		}
		this.aantalInVoorraad = aantalInVoorraad;
	}
	public  double getPrijsInEuro() {
		return prijsInEuro;
	}
	public final void setPrijsInEuro(double prijsInEuro) {
		this.prijsInEuro = prijsInEuro;
	}
	
	private void setSoort(char soortCode) {
		boolean isValid = false;
		
		for(SoortCode code : SoortCode.values()) {
			if(code.name().equals(Character.toString(soortCode))) {
				isValid = true;
			}
		}
		
		if(!isValid){
			throw new IllegalArgumentException("soort moet ofwel a b of c zijn");
		}
		this.soortCode = soortCode;
	}
	
	private void setHoogteInCm(int hoogteInCm) {
		if(IntUtils.isIntBelowRange(hoogteInCm,MIN_HOOGTE+1) || hoogteInCm > MAX_HOOGTE) {
			throw new IllegalArgumentException("number is not between 0 & 400");
		}
		this.hoogteInCm =hoogteInCm;
	}
	public double berekenVerkoopprijs() {
		return prijsInEuro + (this.prijsInEuro /100 )*BTW_PERCENTAGE;
	}
	
	private void controleerNaam(String naam) {
		if(StringUtils.stringValidChecker(naam)) {
			throw new IllegalArgumentException("Naam mag niet leeg zijn");
		}
	}
	
	
	
	


}
