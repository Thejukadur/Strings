package Strings;

public class first {
	public static void main(String[] args) {
		String firstName = "Theju";
		String secondName = "tej";
		String concatname = firstName.concat("Teju").concat(secondName);
		System.out.println(concatname);
		System.out.println(concatname.length());
		System.out.println(concatname.charAt(4));
		System.out.println(concatname.substring(0,5));
		System.out.println(firstName.equals(firstName));
		System.out.println(concatname.toUpperCase());
		System.out.println(concatname.toLowerCase());
	}

}
