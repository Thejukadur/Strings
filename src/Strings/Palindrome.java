package Strings;

public class Palindrome {
	public static void main(String[] args) {
		String str = "madam";
		StringBuilder sb  = new StringBuilder(str);
		System.out.println(sb.reverse());
		String str1 = new String(sb);
		System.out.println(str1);
		if(str.equalsIgnoreCase(str1)) {
			System.out.println("Given String is palindrome");
		}
		else {
			System.out.println("Given String is not a palindrome");
		}
	}

}
