package Interface;

public class SBI implements BankService{
	double balance;
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Balance is " + balance);
		
	}
	
	public void withdraw(double amount) {
		if(balance > amount) {
			balance -= amount;
			System.out.println("Balance is" + balance);
		} else {
			System.out.println("Insufficient fund..");
		}
	}
	
	public void checkBalance() {
		System.out.println(balance);
	}
	
	public void tranfer(double amount , String toAccount) {
		if(balance > amount ) {
			balance -= amount;
			System.out.println("Balance is" + balance);
			System.out.println("Amount " + amount + " is transferred to " + toAccount + " number...");
		}
		
	}

}
