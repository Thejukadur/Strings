package StaticInnerClass;

public class Calculatro {
	public static class MathOperations {
		public static int add(int a, int b) {
			return a + b;
		}
		public static int difference(int a, int b) {
			return a - b;
		}
		public static int mul(int a, int b) {
			return a * b;
		}
		public static double div(double a, double b) {
			return a / b;
		}
	public static void main(String[] args) {
		int sum = Calculatro.MathOperations.add(3, 4);
		int sub = Calculatro.MathOperations.difference(5, 4);
		int Mult = Calculatro.MathOperations.mul(4, 677);
		double div = Calculatro.MathOperations.div(88.2, 44.4);
		
		System.out.println("Sum is " + sum);
		System.out.println("Sub is " + sub);
		System.out.println("Multiplication is " + Mult);
		System.out.println("Division is " + div);
	}
		
	}

}
