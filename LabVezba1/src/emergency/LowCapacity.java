package emergency;

public class LowCapacity extends Exception {

	private final double capacity;
	
	public LowCapacity(double capacity) {
		super(String.format("UZBUNA: Kapacitet najprostranijeg Eagla (%.1f t) je ispod minimalnih 100 tona!", capacity));
		this.capacity = capacity;
	}
}
