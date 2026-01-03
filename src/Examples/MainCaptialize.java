package Examples;

import java.util.Arrays;
import java.util.Scanner;



public class MainCaptialize {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String[] words = str.split(" ");
		StringBuilder sb = new StringBuilder();
		for(String word : words) {
			String firstLetter = word.substring(0, 1).toUpperCase();
			String restLetter= word.substring(1).toLowerCase();
			sb.append(firstLetter + restLetter + " ");
			

			
		}
		System.out.print(sb);
		sc.close();
		
		
	
				
		
	}

}
