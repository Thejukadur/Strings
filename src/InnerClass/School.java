package InnerClass;

public class School {
	private String schoolName = "M.S.R English School";
	
	class Student {
		void studentInfo() {
			System.out.println("Student is studing at " + schoolName);
		}
	}
/*void schoolInfo() {
Student s = new Student();
s.studentInfo();*/
}

