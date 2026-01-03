package Examples;

import java.util.Arrays;
import java.util.Scanner;

public class FrequencyCount {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
//		char[] arr1 = str.toCharArray();
//		
//		System.out.println(str);
//		System.out.println(Arrays.toString(arr1));
//		for(int i = 0;i<=arr1.length-1;i++) {
//			char ch = arr1[i];
//			
//			int count = 1;
//			for(int j=0;j<i;j++) {
//				if(arr1[j] == ch) {
//					count = 0;
//					break;
//				}
//			}
//			if(count == 1 ) {
//			for(int j =i+1; j<=arr1.length-1;j++) {
//				if(arr1[j] == ch) {
//					count++;
//			}
//				
//		}
//			System.out.println(ch + ":" + count);
//			
//			
//	}
//		}
		
//		/
		
		int[] freq = new int[256];
		for(int i =0;i<str.length();i++) {
			char ch = str.charAt(i);
			freq[ch]++;
		}
		
		for(int i = 0;i<256;i++) {
			if(freq[i]>0) {
				System.out.println((char) i + ":" + freq[i]);
			}
		}
		
}
}
