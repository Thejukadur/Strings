package Examples;

import java.util.Arrays;
import java.util.Scanner;

public class ToggleEachWord {
	public static void main(String[] args) {
		
		String s="TheJu";
		
		char[] arr = s.toCharArray();
		for(int i=0;i<=s.length()-1;i++) {
			
			int res = Character.getType(arr[i]);
			
			
			if(res == 1) {
				arr[i] = Character.toLowerCase(arr[i]);
				
			}
			else {
				arr[i] = Character.toUpperCase(arr[i]);
			}
			
		}
		//System.out.println(Arrays.toString(arr));
		String str = new String(arr);
		System.out.println(str);
		
	}

}
