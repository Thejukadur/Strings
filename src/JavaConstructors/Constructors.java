package JavaConstructors;

public class Constructors {
	String name;
	int age;
	String grade;
	
	
	Constructors(String n, int a, String g) {
		name = n;
		age = a;
		grade = g;
		}
 
	public void display() {
		System.out.println(name + ", " + age + ", " + grade + ".");
	}
}
