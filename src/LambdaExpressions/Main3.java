package LambdaExpressions;

public class Main3 {
	public static void main(String[] args) {
		NumberTester nt = n -> n % 2 == 0;
		System.out.println(nt.isEven(5));
	}

}
