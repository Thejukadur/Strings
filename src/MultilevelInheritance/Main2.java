package MultilevelInheritance;

public class Main2 {
	public static void main(String[] args) {
		Person2 g = new Person2();
		g.name = "Theju";
		g.age =23;
		g.display();
		Student g1 = new Student();
		g1.name="Benaka";
		g1.age=24;
		g1.studentId=223;
		g1.dispaly();
		GraduateStudent g3 = new GraduateStudent();
		g3.name="Tharu";
		g3.age=23;
		g3.studentId=222;
		g3.graduationYear=2025;
		g3.display();
		
	}

}
