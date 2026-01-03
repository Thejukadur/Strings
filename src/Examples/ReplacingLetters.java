package Examples;

import java.util.Scanner;

public class ReplacingLetters {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		String word1 = sc.next();
		String word2 = sc.next();
		String word3 = sc.next();
		
		System.out.println(replacingVowels(word1));
		System.out.println(replacingConsonants(word2));
		System.out.println(capatializing(word3));
	}
	
	public static String replacingVowels(String word) {
		return word.replaceAll("(?i)[aeiou]", "%");
	}
	
	public static String replacingConsonants(String word) {
		return word.replaceAll("(?i)[^aeiou\\W\\d_]", "#");
	}
	
	public static String capatializing(String word) {
		return word.toUpperCase();
	}

}
