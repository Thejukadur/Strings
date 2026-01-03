package JavaEncapsulation;

public class AccountBalanceMain {
	public static void main(String[] args) {
		AccountBalance a1 = new AccountBalance();
		System.out.println("CurrentBalance " + a1.getBalance());
		a1.setBalance(-20000);
		System.out.println("CurrentBalance " + a1.getBalance());
		
	}
}
