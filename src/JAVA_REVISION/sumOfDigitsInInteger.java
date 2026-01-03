package JAVA_REVISION;

public class sumOfDigitsInInteger {
		public static void main(String[] args) {
			int num = 12345;
			int rev = 0;
			while(num != 0) {
				int lastDigit = num % 10;
				 rev +=  lastDigit;
				num = num / 10;
			}
			System.out.println(rev);
		}
}
