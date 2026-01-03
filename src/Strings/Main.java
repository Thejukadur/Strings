package Strings;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		/*Scanner sc = new Scanner(System.in);
		StringBuffer s = new StringBuffer(sc.nextLine());
		StringBuffer s1 = new StringBuffer(sc.nextLine());
		StringBuffer s2 = new StringBuffer(sc.nextLine());
		s = s.append(s1);
		s = s.append(s2);
		System.out.println(s);*/
		
		/*StringBuilder sb = new StringBuilder();
		sb.append("Heelo");
		sb.append(" ");
		sb.append("World!");
		String greeting= sb.toString();
		System.out.println(greeting);*/
		
		String name = "Theju";
		System.out.println(name.charAt(name.length()-1));
		String friendName = "Tharun";
		System.out.println(name.equalsIgnoreCase(friendName));
		System.out.println(name.indexOf('e'));
		System.out.println(name.substring(0, 2));
		String greeting = "Hello, there how are you";
		String subString = "Hello";
		if(greeting.contains(subString)) {
			System.out.println("Yes, it contains the subString");
		} else {
			System.out.println("No, it does not contains");
		}
		
		
		
	}

}
