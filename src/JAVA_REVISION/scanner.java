package JAVA_REVISION;
import java.util.Scanner;

public class scanner {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the userName");
		String input = sc.nextLine();
		System.out.println(firstCharacter(input));
	}
	public static char firstCharacter(String name) {
		return name.charAt(0);
	}

}
