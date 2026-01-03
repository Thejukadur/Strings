package Interface;

public interface BankService {
	public void deposit(double amount);
	public void withdraw(double amount);
	public void checkBalance();
	public void tranfer(double amount , String toAccount);
	

}
