package superKeyword;

public class Car extends Vehicle {
	int seatingCapacity;
	public Car(String make, String model, int year, int seatingCapacity) {
		super(make, model, year);
		this.seatingCapacity = seatingCapacity;
	}
		
	public void displayDetails() {
		System.out.println("Car make: " + make);
		System.out.println("Car model: " + model);
		System.out.println("Manufacturing year: " + year);
		System.out.println("Seating Capacity: "+ seatingCapacity);
	
 	}
}
