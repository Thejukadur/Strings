package Strings;

import java.util.Scanner;

public class Occurances {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1 = sc.nextLine();
		char c = sc.next().charAt(0);
		int count = 0;
		System.out.println(str1);
		System.out.println(c);
		for(int i=0;i<=str1.length()-1;i++) {
			if(str1.charAt(i) == c) {
				count++;
			}
		}
		System.out.println(count);
	}

}
