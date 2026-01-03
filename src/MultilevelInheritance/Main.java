package MultilevelInheritance;

public class Main {
	public static void main(String[] args) {
		
	
	Manager m = new Manager();
	
	m.id=12;
	m.name="Theju";
	m.Department = "Developer";
	m.teamSize = 12;
	
	System.out.println(m.id + " " +m.name + " " +m.Department + " " +m.teamSize);
	m.introduce();
	m.work();
	m.conductMeeting();

}
}
