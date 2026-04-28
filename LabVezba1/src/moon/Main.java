package moon;

import java.io.IOException;

import emergency.LowCapacity;

public class Main {
	
	private static final String PUTANJA_PODATAKA = "src";
	
	public static void main(String args[]) {
		MoonBaseAlpha baza = new MoonBaseAlpha();
		
		System.out.println("Registracija Eaglova");
		int[] redniBrojevi = {1, 2, 3, 4, 5, 6, 7};
		
		for(int rb : redniBrojevi) {
			try {
				Eagle eagle = new Eagle(rb, PUTANJA_PODATAKA);
				baza.UlazEagla(eagle);
			} catch(IOException e) {
				System.err.println("Greska pri ucitavanju Eagla #" + rb + ": " + e.getMessage());
			}
		}
		System.out.println();
		try {
			baza.Uzbuna();
			System.out.println("\nUzbuna zavrsena uspesno.");
		} catch(LowCapacity e) {
			System.err.println("[KRITICNO]: " + e.getMessage());
			System.err.println("Program se prekida zbog nedovoljnog kargo kapaciteta.");
			System.exit(1);
		} catch(IOException e) {
			System.err.println("\n[GRESKA]: Problem sa binarnom datotekom: " + e.getMessage());
			System.exit(2);
		}
	}
}
