package JavaConstructors;

public class ShadowingMain {
	public static void main(String[] args) {
		Shadowing s1 = new Shadowing("Laptop", 150000, "Education");
		Shadowing s2 = new Shadowing("Hero xpluse",200000, "MotorRiding");
				s1.displayDetails();
				s2.displayDetails();
	}
}
