package AnonmyousClass;

public class Eventhandler {
	void organise() {
		Helper v = new Helper() {
			
			@Override
			public void help() {
				System.out.println("Volunteer is going to help");
			}
		};
		v.help();
	}
}
