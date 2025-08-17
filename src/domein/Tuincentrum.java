package domein;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import dto.PlantDTO;
import persistentie.PlantMapper;
import utils.IntUtils;
import utils.PlantHandleService;

public class Tuincentrum 
{
	private List<Plant> planten;
	private final PlantMapper plantMapper;

	public Tuincentrum() 
	{
		plantMapper = new PlantMapper();
		this.planten = plantMapper.geefPlanten();
	}

	public void voegPlantToe(Plant plant) 
	{ 
		boolean isFound = false;
		for (Plant plantInLijst : planten) {
			if(plantInLijst.getNaam().equals(plant)) {
				plantInLijst.setAantalInVoorraad(plantInLijst.getAantalInVoorraad() + plant.getAantalInVoorraad());
				isFound=true;
			}
		}
		if(!isFound) {
			planten.add(plant);
		}
		
	}

	public List<Plant> getPlanten() {
		return planten;
	}

	//TODO maakOverzichtPlantenPerHoogte 
	public int[] maakOverzichtPlantenPerHoogte() {
		int[] intArray = new int[3];
		int kleinerDan = 0,tussen = 0,groterDan =0;
		
		for (Plant plant : planten) {
			int hoogte = plant.getHoogteInCm();
			if(IntUtils.isIntBelowRange(hoogte,80)) {
				kleinerDan++;
			}
			if(hoogte>= 80 && hoogte < 101) {
				tussen++;
			}
			if(hoogte > 100) {
				groterDan++;
			}
		}
		intArray[0] = kleinerDan;
		intArray[1] = tussen;
		intArray[2] = groterDan;
		return intArray;
		
	}
	
	

	public double bepaalWaardeVerkoop() {
		//TODO
		return planten.stream().mapToDouble(x->x.berekenVerkoopprijs()*x.getAantalInVoorraad()).sum();
	}

	//TODO geefPlanten
	public PlantDTO[] geefAllePlanten(boolean inVoorraad) {
		if(inVoorraad) {
			return PlantHandleService.mapPlantenLijstToDtoArray(planten.stream().filter(x->x.getAantalInVoorraad() != 0).toList());
		}
		return PlantHandleService.mapPlantenLijstToDtoArray(planten);
		
	}
	
	
	

}
