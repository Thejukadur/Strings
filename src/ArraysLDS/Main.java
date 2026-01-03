package ArraysLDS;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		/*int[] arr = new int[5];
		Arrays.fill(arr, 10);
		for(int i = 0; i <= arr.length-1;i++) {
			System.out.println(arr[i]);
		}*/
		
		int[] arr = {100, 200, 300, 400, 500};
		/*for(int price:prices) {
			System.out.print(price + " ");
		}*/
		
		int i = 0;
		while(i < arr.length) {
			System.out.println("The prices of product " + (i+1) + " "  + arr[i] + " ");
			i++;
		}
		
	}

}
