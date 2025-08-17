package cui;


import java.util.Scanner;

import domein.DomeinController;

import dto.PlantDTO;

public class TuincentrumApplicatie 
{
	private final DomeinController dc;
	
	private Scanner input = new Scanner(System.in);

	public TuincentrumApplicatie(DomeinController dc) {
		this.dc = dc;
	}

	public void start() 
	{
		boolean keepGoing = true;
		String[] menuKeuzes = {"Toon overzicht alle planten", "Toon overzicht voorradige planten","Voeg plant toe","Geef overzicht per hoogte",  "Geef verkoopwaarde", "Stoppen"};
		
		while(keepGoing) {
		int keuze = maakMenuKeuze(menuKeuzes,"Wat kies je? ");

		//TODO
		switch (keuze) {
		    case 1 -> geefPlantenInVoorraad(false);
		    case 2 -> geefPlantenInVoorraad(true);
		    case 3 -> voegPlantToe();
		    case 4 -> maakOverzichtPlantenPerHoogte();
		    case 5 -> System.out.printf("De verkoopwaarde van de stock in EUR: %.2f%n" ,dc.bepaalWaardeVerkoop());
		    case 6 -> keepGoing = false;
			}
		}
			
	}
	
	private int maakMenuKeuze(String[] keuzes, String hoofding) 
	{
		 System.out.println(hoofding);
		 for(int i =0; i < keuzes.length;i++) {
			 System.out.printf("%d %s%n",i+1,keuzes[i]);
		 }
		 System.out.print("jouw keuze: ");
		 return Integer.valueOf(input.nextLine());
		 
	}
	

	private void voegPlantToe()
	{
		System.out.print("geef de naam: ");
		String naam = input.nextLine();
		System.out.print("geef de soortcode(A,B,C): ");
		String code = input.nextLine();
		System.out.print("Geef de hoogte in cm: ");
		int hoogte = Integer.valueOf(input.nextLine().trim());
		System.out.print("Geef de prijs in EUR: ");
		double prijs = Double.valueOf(input.nextLine().trim());
		System.out.print("Hoeveel in voorraad? ");
		int voorraad = Integer.valueOf(input.nextLine().trim());
		
		dc.voegPlantToe(naam, code.charAt(0), hoogte, prijs, voorraad);
	}
	
	
	// Bepaal aantal planten tss 0-80cm, 80cm-1m, groter dan 1 m
	private void maakOverzichtPlantenPerHoogte()
	{
		int[] hoogtes = dc.maakOverzichtPlantenPerHoogte();
		System.out.printf("%20s%20s%20s%n","kleinder dan 80 cm","80-100 cm","groter dan 1m");
		System.out.printf("%20d%20d%20d%n",hoogtes[0],hoogtes[1],hoogtes[2]);
	}
	
	private void geefPlantenInVoorraad(boolean inVoorraad)
	{
		PlantDTO[] plantenLijst = dc.geefAllePlanten(inVoorraad);
		for (int i = 0; i < plantenLijst.length; i++) {
			PlantDTO plant = plantenLijst[i];
			System.out.printf("%s met code %s, %d cm hoog, kost EUR %.2f: %d in voorraad%n",
					plant.naam().toUpperCase(),plant.soortCode(),plant.hoogteInCm(),plant.prijsInEuro(),plant.AantalInvoorraad());
		}
		
	}
}
