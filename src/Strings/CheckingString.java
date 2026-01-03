
package Strings;

import java.util.Scanner;

public class CheckingString {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		String str1 = sc.nextLine();
		String str2 = "";
		System.out.println(str1.startsWith("Java"));
		System.out.println(str1.endsWith("Programming"));
		System.out.println(str2.isEmpty());
	}

}
