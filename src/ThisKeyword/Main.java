package ThisKeyword;

public class Main {
	public static void main(String[] args) {
		Course course1 = new Course("Introduction to Java");
		Course course2 = new Course("Introduction to Java", "JAVA102");
		Course course3 = new Course("Introduction to Java", "JAVA102",30);
		course1.displayDetails();
		course2.displayDetails();
		course3.displayDetails();
		
	}

}
