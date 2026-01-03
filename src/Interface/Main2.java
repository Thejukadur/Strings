package Interface;

public class Main2 {
	public static void main(String[] args) {
		BankService sbi = new SBI();
		bankOperations(sbi);
	}
	public static void bankOperations(BankService bs) {
		bs.deposit(50000);
		bs.withdraw(25000);
		bs.checkBalance();
		bs.tranfer(10000, "1234Theju");
	}
}
