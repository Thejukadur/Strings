package Strings;

import java.util.Arrays;
import java.util.Scanner;

public class Reversing {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		char[] arr1 = str.toCharArray();
		for(int i = 0;i<=arr1.length-1;i++) {
			System.out.print(arr1[i]+" ");
		}
		System.out.println();
		char[] arr2 = new char[arr1.length];
		for(int i = 0;i<=arr1.length-1;i++) {
			arr2[i]=arr1[arr1.length-1-i];
		}
//		for(int i = 0;i<=arr2.length-1;i++) {
//			System.out.print(arr2[i]);
//		}
//		System.out.println();
		System.out.println(Arrays.toString(arr2));
		
	}

}
