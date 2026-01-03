package JavaEncapsulation;

public class ABWmain {
	public static void main(String[] args) {
		ABW a = new ABW();
		
		a.deposit(10000);
		System.out.println(a.getBalance());
		a.withDraw(1000);
		System.out.println(a.getBalance());
		a.setAccountNumber("1233");
		//System.out.println(a.getAccountNumber());
		a.deposit(22000);
		System.out.println(a.getBalance());
		a.withDraw(32000);
		//System.out.println(a.getBalance());
		
	}
}
