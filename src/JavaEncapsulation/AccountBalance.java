package JavaEncapsulation;

public class AccountBalance {
	private double balance = 12000;
	
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double amount) {
		if(amount > 0) {
			balance = amount;
		} else {
			System.out.println("Inavlid amount");
		}
	}
}
