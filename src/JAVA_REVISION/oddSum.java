package JAVA_REVISION;

public class oddSum {
	public static void main(String[] args) {
		int oddSum = 0;
		for(int i = 1; i <= 50; i++) {
			if(i % 2 != 0)
			{
				oddSum += i;
			}
		}
		System.out.println(oddSum);
	}

}
