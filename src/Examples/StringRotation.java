package Examples;

import java.util.Arrays;
import java.util.Scanner;

public class StringRotation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		int n = sc.nextInt();
		String direction = sc.next().toLowerCase();
		String rotatedString = "";
		if(direction.equals("left")) {
			rotatedString = str.substring(n) + str.substring(0, n);
		}
		else if(direction.equals("right")) {
			rotatedString = str.substring(str.length()-n) + str.substring(0, str.length()-n);
		}
		else {
			System.out.println("give me correct input");
		}
		System.out.println(rotatedString);
	}

}
