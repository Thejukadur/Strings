package LambdaExpressions;

public class Main2 {
	public static void main(String[] args) {	
	
	Transform lambda = s -> s.toUpperCase();
	String name="theju";
	System.out.println(lambda.transform(name));
	}
}
