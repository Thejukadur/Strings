package JAVA_REVISION_Static;
import java.util.Scanner;

public class TCmain {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the scale ");
	String scale = sc.nextLine();
	System.out.println("Enter the Temperature");
	double temperature = sc.nextDouble();
	
	if(scale.equalsIgnoreCase("Celisus")) {
		double fahrenheit = TemperatureConvertor.celsiusToFahrenheit(temperature);
		System.out.println("Temperature in fahrenheit is :" + fahrenheit);
	} else if (scale.equalsIgnoreCase("Fahrenheit")) {
		double celsius = TemperatureConvertor.fahrenheitToCelsius(temperature);
		System.out.println("Temperature in Celsius is :" + celsius);
	} else {
		System.out.println("Invalid scale");
	}

}
}
