package AnonmyousClass;

public class Main {
	public static void main(String[] args) {
		Helper h = new Helper() {
			
			@Override
			public String help() {
				return "Volunteer is going to help";
				
			}
		};
		System.out.println(h.help());
	}
}
