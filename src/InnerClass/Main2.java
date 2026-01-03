package InnerClass;

public class Main2 {
	public static void main(String[] args) {
		Car n = new Car("Toyota Fortuner");
		Car.Engine e = n.new Engine(300);
		e.start();
	}

}
