package InnerClass;

import InnerClass.Son.Mother;

public class Main3 {
	public static void main(String[] args) {
		Son s = new Son("Theju");
		Son.Mother m = s.new Mother("Bhagya");
		m.relation();

}
}
