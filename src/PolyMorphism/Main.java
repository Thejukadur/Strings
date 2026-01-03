package PolyMorphism;



public class Main {
	public static void main(String[] args) {
		Robot r = new Robot();
		operateRobo(r);
		Robot r1 = new Robot();
		operateRobo(r1);
		Robot cr = new CleaningRobo();
		operateRobo(cr);
		Robot ir = new IndustrialRobo();
		operateRobo(ir);
		
		
	}
	public static void operateRobo(Robot e) {
		e.learn();
		e.Charge();
		e.tasks();
	}

}
