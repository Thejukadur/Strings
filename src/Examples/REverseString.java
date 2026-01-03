package Examples;

import java.util.Arrays;
import java.util.Scanner;

public class REverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		char[] arr =str.toCharArray();
		char[] arr1 = new char[arr.length];
		System.out.println(Arrays.toString(arr));
		for(int i=0;i<=arr1.length-1;i++) {
			arr1[i] = arr[arr.length-1-i];
		}
		System.out.println(new String(arr1));
		
	}

}
