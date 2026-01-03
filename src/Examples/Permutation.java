package Examples;

import java.util.Scanner;

public class Permutation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		String prefix = "";
		getPermutation(s,prefix);
		
	}
	public static void getPermutation(String s, String prefix) {
		if(s.length()==0) {
			System.out.println(prefix);
		}
		else {
			for(int i=0;i<=s.length()-1;i++) {
				char ch = s.charAt(i);
				String remaining = s.substring(0, i) + s.substring(i+1);
				getPermutation(remaining, prefix+ch);
			}
		}
	}

}
