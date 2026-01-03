package HasARelationship;

public class Mobile {
	String brand;
	int cost;
	public Mobile(String brand, int cost) {
		super();
		this.brand = brand;
		this.cost = cost;
	}
	OS os = new OS("Android","16");
	Charger ref;

}
