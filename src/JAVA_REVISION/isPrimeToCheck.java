package JAVA_REVISION;
import java.util.Scanner;

public class isPrimeToCheck {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the startNum");
		/*int  num  = sc.nextInt();
		boolean isPrime = true;
		if(num <= 1) {
			isPrime = false;
		} 
		
		else {
			for(int i = 2; i <= num/2; i++) {
		
		
			if(num % i == 0) {
				isPrime = false;
				break;
			}
			}
		}
		
		if(isPrime) {
			System.out.println(num + " number is  a prime number");
		} else {
			
		
		
			System.out.println(num + " number is  not a prime number");
	}*/
		
//printing prime numbers in a range
	int num1 = sc.nextInt();
	System.out.println("Enter the secondNum");
	int num2 = sc.nextInt();
		for(int i = num1; i <= num2; i++) {
		Number num = new Number();
		boolean res = num.isPrime(i);
		if(res == true ) {
			System.out.println(i);
		
		}
	}
	}
}
	

