package ArraysLDS;

import java.util.Scanner;

public class TwoDArray {
	public static void main(String[] args) {
		/*int[][] arr = {
				{80, 90, 70 ,40},
				{88, 98, 78, 48},
				{87, 54, 74, 98},
				{77, 85, 95, 65}
		};
				
		for(int i = 0; i<=arr.length-1;i++) {
			for(int j=0; j<=arr[i].length-1;j++) {
				System.out.print(arr[i][j] + " ");
				
					
				}
			System.out.println();
			}*/
		Scanner s= new Scanner(System.in);
		int[][] arr = new int[3][4];
		for(int i = 0;i<=arr.length-1;i++) {
			for(int j = 0;j<=arr[i].length-1;j++) {
				arr[i][j] = s.nextInt();
			}
		}
		
		for(int i = 0;i<=arr.length-1;i++) {
			for(int j = 0;j<=arr[i].length-1;j++) {
				System.out.print(arr[i][j] );
				if(j!=arr[i].length-1) {
					System.out.print(", ");
				}
			}
			System.out.println();
		}
		
		
		
		}
	}


