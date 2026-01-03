package JavaConstructors;

public class DefaultConstructors {
String name;
int age;

public DefaultConstructors(String studentName,int ageStudent) {
	name = studentName;
	age = ageStudent;
}
DefaultConstructors() {
	
}

public void displayDetails() {
	System.out.println(name);
	System.out.println(age);
}
}
