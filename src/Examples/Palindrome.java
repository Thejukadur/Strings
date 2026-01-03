package Examples;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		StringBuilder sb = new StringBuilder(s);
		sb.reverse();
		String str = new String(sb);
		System.out.println(str);
		if(str.equals(s)) {
			System.out.println("the String " + str + " can be the Palindrome");
		}
		else {
			System.out.println("the string " + str + " cannot be the palindrome.") ;
		}
	}

}
