package HybridInheritance;

public class Main {
	public static void main(String[] args) {
		Professor p = new Professor();
		System.out.println(p.name = "Theju");
		System.out.println(p.Department= "Physics");
		p.conductLecture();
		
		Student s = new Student();
		System.out.println(s.name = "Theju");
		System.out.println(s.major = "Social");
		s.attendLecture();
		
		ResearchAssistance rs = new ResearchAssistance();
		System.out.println(rs.name = "Benaka");
		System.out.println(rs.researchTopic="Mechanial company");
		rs.conductLecturr();
	}

}
