package LambdaExpressions;

public class Main {
	public static void main(String[] args) {
		/*Calculator c = new Calculator() {
			
			@Override
			public int operate(int a, int b) {
				
				return  a + b;
			}
		};*/
		
		Calculator lambda = (a,b) -> a + b;
		
		System.out.println(lambda.operate(3,4));
		//System.out.println(c.operate(5, 5));
	}

}
