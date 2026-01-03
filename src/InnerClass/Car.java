package InnerClass;

public class Car {
	private String model;

	public Car(String model) {
		super();
		this.model = model;
	}
	
	class Engine {
		private int horsePower;

		public Engine(int horsePower) {
			super();
			this.horsePower = horsePower;
		}
		void start() {
			System.out.println("The " + model + "Engine with horsepower "+ horsePower);
		}
	}
}
