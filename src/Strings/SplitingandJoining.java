package Strings;

import java.util.Scanner;

public class SplitingandJoining {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		String str = sc.nextLine();
		String[] words = str.split(" ");
		for(String word : words) {
			System.out.println(word);
		}
		
		String str2 = str.join("-", words);
		System.out.println(str2);
	}

}
