package Interface;

public class HomeSecurity implements SmartDevice {
	public void switchON() {
		System.out.println("Security is fully armed");
	}
	
	public void switchOFF() {
		System.out.println("Secrity is disdarmed..");
	}

}
