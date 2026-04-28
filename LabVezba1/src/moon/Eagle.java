package moon;

import java.io.*;

public class Eagle implements Comparable<Eagle> {
	
	private final int redniBroj;
	private final double kapacitet; // u tonama
	
	public Eagle(int redniBroj, String putanja) throws IOException {
		this.redniBroj = redniBroj;
		this.kapacitet = UcitajKapacitet(putanja);
	}
	
	public double UcitajKapacitet(String putanja) throws IOException {
		String imeDatoteke = putanja + "/" + redniBroj + ".txt";
		try(BufferedReader br = new BufferedReader(new FileReader(imeDatoteke))) {
			String linija = br.readLine();
			if(linija.isBlank() || linija == null) {
				throw new IOException("Datoteka " + imeDatoteke + " je prazna.");
			}
			return Double.parseDouble(linija.trim());
		} catch(NumberFormatException e) {
			throw new IOException("Neispravan format kapaciteta u datoteci: " + imeDatoteke, e);
		}
	}
	
	public int GetRedniBroj() {
		return redniBroj;
	}
	
	public double GetKapacitet() {
		return kapacitet;
	}
	
	@Override
	public int compareTo(Eagle drugi) {
		return Double.compare(this.kapacitet, drugi.kapacitet);
	}
	
	@Override
	public String toString() {
		return String.format("Eagle #%d | kapacitet: %.1f t", redniBroj, kapacitet);
	}
}
