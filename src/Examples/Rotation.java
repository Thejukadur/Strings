package Examples;

import java.util.Scanner;

public class Rotation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		if(isRotation(s1,s2)) {
			System.out.println("The string " + s2  + " is rotation of " + s1);
		} else {
			System.out.println("The string " + s2+ " is not rotation of " + s1);
		}
		sc.close();
	}
	public static boolean isRotation(String s1, String s2) {
		if(s1.length() != s2.length()) {
			return false;
		} else {
			String concatenate = s1 + s1;
			return concatenate.contains(s2);
			
		}
	}

}
