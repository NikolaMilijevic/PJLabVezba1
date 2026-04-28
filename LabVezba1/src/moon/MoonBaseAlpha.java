package moon;

import java.util.*;
import java.io.*;
import emergency.LowCapacity;

public class MoonBaseAlpha {
	
	public static final int BROJ_TOP_EAGLOVA = 3;
	public static final double MIN_KAPACITET = 100.0;
	public static final String BINARNA_DATOTEKA = "eagle.bin";
	
	private final ArrayList<Eagle> eaglovi;
	
	public MoonBaseAlpha() {
		this.eaglovi = new ArrayList<>();
	}
	
	public void UlazEagla(Eagle eagle) {
		if(eagle == null) {
			throw new IllegalArgumentException("Eagle ne sme biti null.");
		}
		eaglovi.add(eagle);
		System.out.println("Registrovan: " + eagle);
	}
	
	public void Uzbuna() throws LowCapacity, IOException {
		if(eaglovi.isEmpty()) {
			System.out.println("UZBUNA: Nema registrovanih Eaglova!");
			return;
		}
		
		ArrayList<Eagle> sortirani = new ArrayList<>(eaglovi);
		Collections.sort(sortirani, Collections.reverseOrder());
		
		System.out.println("UZBUNA: Rang lista po nosivosti: ");
		for(Eagle e : sortirani) {
			System.out.println(" " + e);
		}
		
		Eagle najprostraniji = sortirani.get(0);
		
		if(najprostraniji.GetKapacitet() < MIN_KAPACITET) {
			throw new LowCapacity(najprostraniji.GetKapacitet());
		}
		
		int brUpisa = Math.min(BROJ_TOP_EAGLOVA, sortirani.size());
		
		try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(BINARNA_DATOTEKA))) {
			for(int i=0; i<brUpisa; i++) {
				dos.writeInt(sortirani.get(i).GetRedniBroj());
			}
		}
		
		System.out.println("\nTop " + brUpisa + " Eaglova upisano u '" + BINARNA_DATOTEKA + "':");
		for(int i=0; i<brUpisa; i++) {
			System.out.printf(" %d, Eagle #%d%n", i + 1, sortirani.get(i).GetRedniBroj());
		}
	}
}
