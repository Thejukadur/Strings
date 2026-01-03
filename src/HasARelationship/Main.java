package HasARelationship;



public class Main {
	public static void main(String[] args) {
		Engine powerfullEngine = new Engine("V8 Engine horsepower", "450hp");
		
		
		Car sportsCar = new Car();
		sportsCar.carEngine = powerfullEngine;
		System.out.println("Horsepower: " + sportsCar.carEngine.horsepower + " " +"Model: " +  sportsCar.carEngine.model );
			}

}
