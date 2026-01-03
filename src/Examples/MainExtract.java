package Examples;

import java.util.Scanner;

public class MainExtract {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		String str = sc.nextLine();
		StringBuilder sb = new StringBuilder();
		for(char ch : str.toCharArray()) {
			if(Character.isLetter(ch)) {
				sb.append(ch);
				
			}
		}
		
		System.out.println(sb);
	}

}
