package Examples;

import java.util.Scanner;

public class MainLongestSubstring {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		char [] arr = s1.toCharArray();
		StringBuilder sb = new StringBuilder();
		
		int count = 0;
			for(int i=1;i<=arr.length-1;i++) {
				System.out.println(arr[i]);
				char ch = s1.charAt(i-1);
				System.out.println(ch);
					while(arr[i] != ch) {
						sb.append(ch);
						count++;
						
					}
					break;
					
					
					
					
					
			}
			System.out.println(sb);
			System.out.println(count);
			
	}

}
