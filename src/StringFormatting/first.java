package StringFormatting;

public class first {
	public static void main(String[] args) {
//		String stringFormat = String.format("Hello %s, your total $%.2f", "Ravi",123.4566);
//		System.out.println(stringFormat);
//		
//		String formattedString = String.format("Hello Mr %s, Your total cost spent is $%.2f", "Theju",1233.867786767);
//		System.out.println(formattedString);
		
		int number = 1234567890;
		String str = String.format("Prize of the car named Lamborgini, %d",number);
		System.out.println(str);
	}

}
