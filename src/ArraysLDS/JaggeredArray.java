package ArraysLDS;

import java.util.Scanner;

public class JaggeredArray {
	public static void main(String[] args) {
		int[][] ja = new int[3][];
		ja[0] = new int[2];
		ja[1] = new int[3];
		ja[2] = new int[4];
		
		Scanner sc= new Scanner(System.in);
		for(int i = 0; i<=ja.length-1;i++) {
			for(int j = 0; j<=ja[i].length-1; j++) {
				ja[i][j] = sc.nextInt();
			}
			
		}
		
		for(int i = 0; i<=ja.length-1;i++) {
			for(int j = 0; j<=ja[i].length-1; j++) {
				System.out.print(ja[i][j]);
				if(j!=ja[i].length-1) {
					System.out.print(", ");
				}
			}
			System.out.println();
			
		}
	}

}
