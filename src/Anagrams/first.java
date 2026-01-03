package Anagrams;

import java.util.Arrays;
import java.util.Scanner;

public class first {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String str1 = sc.nextLine();
		str = str.toLowerCase();
		str1 = str1.toLowerCase();
		char[] arr1 = str.toCharArray();
		char[] arr2 = str1.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		System.out.println(Arrays.equals(arr1, arr2));
	}

}
