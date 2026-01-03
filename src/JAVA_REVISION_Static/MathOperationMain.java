package JAVA_REVISION_Static;
import java.util.Scanner;

public class MathOperationMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String operation  = "Subtraction";
		int x = 3;
		int y = 2;
		
		switch(operation) {
		
		case "Addition" :
			System.out.println("Addition of 2 numbers:" + MathOperation.printSum(x, y));
			break;
		
		case "Subtraction" :
				System.out.println("Subtraction of 2 numbers:" + MathOperation.printSub(x, y));
				break;
				
		case "Multiplication" :
			System.out.println("Addition of 2 numbers:" + MathOperation.printMul(x, y));
			break;
		}
		
	}
}
