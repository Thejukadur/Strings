package HirahriachelInheritance;

public class Main {
	public static void main(String[] args) {
		Professor p = new Professor();
		p.name = "Theju";
		p.Department = "Physics";
		System.out.println(p.name);
		System.out.println(p.Department);
		p.conductLecture();
		
		Student s = new Student(); 
			s.name = "Theju";
			s.major = "Physics";
			System.out.println(s.name);
			System.out.println(s.major);
			s.attendLecture();
		
	}
}
