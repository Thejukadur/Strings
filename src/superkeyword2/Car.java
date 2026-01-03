package superkeyword2;

public class Car extends Vehicle {
	String name = "Toyota";
	public void start() {
		super.start();
		System.out.println(this.name + "is about to get started.");
	}
	
	public void display() {
		System.out.println("Parent Name: " + super.name);
		System.out.println("Child NAme: " + this.name);
	}
	

}
