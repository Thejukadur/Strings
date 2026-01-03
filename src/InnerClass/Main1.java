package InnerClass;

public class Main1 {
	public static void main(String[] args) {
		School s1 = new School();
		School.Student s = s1.new Student();
		s.studentInfo();
	}

}
