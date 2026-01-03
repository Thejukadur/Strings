package JAVA_REVISION_Static;

public class Staticblock {
	static String appName;
	static String versin;
	static String  enviornment;
	
	static {
		appName = "myApp";
		versin = "3.20";
		enviornment = "pollutionFree";	
			}
	
	public static void displayDetails() {
		System.out.println("Enter the appName" + appName);
		System.out.println("Enter the version" + versin);
		System.out.println("Enter the enviornment" + enviornment);
	}

}
