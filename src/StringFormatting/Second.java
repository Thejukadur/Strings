package StringFormatting;

import java.text.MessageFormat;

public class Second {
	public static void main(String[] args) {
		String template = "Hello {0},  your account balance as of {1} is {2}";
		String formattedMessage = MessageFormat.format(template, "Theju","1-1-26",2300000);
		System.out.println(formattedMessage);
		String template1 = "Hello Mr {0}, your loan is debited as of {1} is {2}";
		String formatedMessage = MessageFormat.format(template1, "Theju","1/1/2026",2300000);
		System.out.println(formatedMessage);
	}

}
