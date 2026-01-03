package MultilevelInheritance;

public class GraduateStudent extends Student {
	int graduationYear;
	@Override
	public void display() {
		System.out.println("Name is " + name + "and age is " + age + " studentid is " + studentId + " graduationYear is " + graduationYear);
	}

	
	
	
}
