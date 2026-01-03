package Strings;

public class Main2 {
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("hello");
		sb.append("World");
		System.out.println(sb);
		sb.insert(5,",");
		System.out.println(sb);
		sb.delete(5, 6);
		System.out.println(sb);
		sb.reverse();
		
		
		System.out.println(sb);
	}

}
