package SingleInheritance;

public class VCMain {
		public static void main(String[] args) {
			Car myCar = new Car();
			System.out.println("Car has " + myCar.wheels + " wheels, name of the car is " + myCar.carType + " which will give mileage of about " + myCar.mileage);
				myCar.engineStart();
		}

}
