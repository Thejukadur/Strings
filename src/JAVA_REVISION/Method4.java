package JAVA_REVISION;

public class Method4 {
	public static void main(String[] args) {
		int chaiPrice = 10;
		int noOfCups = 4;
		int res = makingChai(10, 4);
		System.out.println("totalCost for noOfCups " + noOfCups + " is" + res);
	}
	static int makingChai(int chaiPrice, int noOfCups) {
		return chaiPrice * noOfCups;
	}

}
