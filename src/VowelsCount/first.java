package VowelsCount;

import java.util.Arrays;
import java.util.Scanner;

public class first {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		char[] arr1 = str.toCharArray();
		System.out.println(Arrays.toString(arr1));
		int count =0;
		for(int i=0;i<=arr1.length-1;i++) {
			if((arr1[i] == 'a') || (arr1[i]=='e') ||(arr1[i]=='i') ||(arr1[i]=='o') ||(arr1[i] =='u')||(arr1[i]=='A')|| (arr1[i]=='E')||(arr1[i]=='I')||(arr1[i]=='O')||(arr1[i]=='U'))  {
				count++;
			}
		}
		System.out.println(count);
	}

}
