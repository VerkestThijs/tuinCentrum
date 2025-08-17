package utils;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import domein.Plant;
import dto.PlantDTO;

public class PlantHandleService {

	public static PlantDTO mapPlantObjectToPlantDTO(Plant plant) {
		return new PlantDTO(plant.getNaam(), plant.getSoortCode(), plant.getHoogteInCm(), plant.getPrijsInEuro(), plant.getAantalInVoorraad());
	}
	
	
	public static PlantDTO[] mapPlantenLijstToDtoArray(List<Plant>plantenlijst ) {
		
		List<PlantDTO> dtos = new ArrayList<PlantDTO>();
		for (Plant plant : plantenlijst) {
			dtos.add(mapPlantObjectToPlantDTO(plant));
		}
		return dtos.toArray(new PlantDTO[0]);
	}
}
