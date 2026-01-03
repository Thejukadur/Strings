package Interface;

public class Main {
	public static void main(String[] args) {
		SmartDevice sl = new SmartLight();
		SmartDevice hs = new HomeSecurity();
		
		toOperate(sl);
		toOperate(hs);
		
	}
	public static void toOperate(SmartDevice sd) {
		sd.switchON();
		sd.switchOFF();
	}

}
