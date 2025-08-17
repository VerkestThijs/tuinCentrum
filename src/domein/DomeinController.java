package domein;

import dto.PlantDTO;

public class DomeinController 
{
	private Tuincentrum tuincentrum;

	public DomeinController() {
		tuincentrum = new Tuincentrum();
	}

	public void voegPlantToe(String naam, char soortCode, int hoogteInCm, double prijsInEuro, int aantalInVoorraad) {
		tuincentrum.voegPlantToe(new Plant(naam, soortCode, hoogteInCm, prijsInEuro, aantalInVoorraad));
		
	}

	public PlantDTO[] geefAllePlanten(boolean inVoorraad) {
		return tuincentrum.geefAllePlanten(inVoorraad);
	}

	
	public double bepaalWaardeVerkoop()
	{
		return tuincentrum.bepaalWaardeVerkoop();
	}

	public int[] maakOverzichtPlantenPerHoogte() 
	{
		return tuincentrum.maakOverzichtPlantenPerHoogte();
	}

}
