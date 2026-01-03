package JAVA_REVISION;
import java.util.Scanner;

public class nthTerm {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number");
		int n = sc.nextInt();
		System.out.println(nthValue(n));
		
	}
	public static int nthValue(int n) {
		int sum = 0;
		for(int i = 1; i <= n; i++) {
			sum += i;
		}
		
		return sum;
	}
}
