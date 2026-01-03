package HasARelationship;

public class Charger {
	String brand;
	int cost;
	public Charger(String brand, int cost) {
		super();
		this.brand = brand;
		this.cost = cost;
	}
	public void charge() {
		System.out.println("Charger is charging the phone");
	}

}
