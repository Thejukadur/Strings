package JAVA_REVISION;

public class fibonacciNumber {
	public static void main(String[] args) {
		/*int n = 10;
		printFibonacci(n);
	}
	public static void printFibonacci(int n) {
		int fib1 = 0;
		int fib2 = 1;
		if(n == 1) {
			System.out.println(fib1);
		} 
		else if (n == 2) {
			System.out.println(fib1);
			System.out.println(fib2);
		} else {
			System.out.println(fib1);
			System.out.println(fib2);
			for(int i = 3 ; i <= n; i++) {
				int newNum = fib1 + fib2;
				System.out.println(newNum);
				fib1 = fib2;
				fib2 = newNum;
				
			}
		}*/
		
		//printing nth fibonacci number
		int n = 10;
		printFibonacci(n);
	}
	
	public static void printFibonacci(int n) {
		int fib1 = 0;
		int fib2 = 1;
		int newNum;
		if(n == 0) {
			System.out.println(fib1);
		} else if(n == 1) {
			System.out.println(fib2);
		} else {
			
			for(int i = 2; i <= n; i++) {
			 newNum = fib1 + fib2;
			  fib1 = fib2;
			  fib2 = newNum;
			}
		
		System.out.println(fib2);
		}
	}
}
