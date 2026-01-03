package JAVA_REVISION;

public class numberManipulationProgramming {
	public static void main(String[] args) {
		int num = 987654;
		int rev = 0;
		while(num != 0) {
			int lastDigit = num % 10;
			rev = (rev * 10) + lastDigit;
			num = num / 10;
;		}
		System.out.println(rev);
	}

}
