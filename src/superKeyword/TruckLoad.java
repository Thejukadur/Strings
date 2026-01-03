package superKeyword;

public class TruckLoad extends Vehicle {
	double payLoadCapacity;
	public TruckLoad(String make, String model, int year, double payLoadCapacity) {
		super(make,model,year);
		this.payLoadCapacity = payLoadCapacity;
	}
	
	public void displayDetails() {
		System.out.println("Truck make: " + make);
		System.out.println("Truck  model: " + model);
		System.out.println("Manufacturing year: " + year);
		System.out.println("PayLoad Capacity: "+ payLoadCapacity);

}
}
