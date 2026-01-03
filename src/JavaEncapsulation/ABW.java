package JavaEncapsulation;

public class ABW {
		private String accountNumber;
		private double balance = 0;
		
		public void setAccountNumber(String number) {
			if(number != null && number.length() >= 6) {
				accountNumber = number;
			} else {
				System.out.println("Invalid account number");
			}
		}
		
		public void deposit(double amount) {
			if(amount > 0) {
				balance += amount;
			} else {
				System.out.println("Please provid correct amount");
				
			}
		}
		
		public void withDraw(double amount) {
			if(amount > 0 && amount <= balance) {
				balance -= amount;
			} else {
				System.out.println("Your balance is insufficient");
			}
					
		}
		
		public String getAccountNumber() {
			return accountNumber;
		}
		
		public double getBalance() {
			return balance;
		}
		
}
