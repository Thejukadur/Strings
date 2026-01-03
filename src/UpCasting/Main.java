package UpCasting;



public class Main {
	public static void main(String[] args) {
		Device d = new SmartPhone();
		d.powerOn();
		Device a = new AndroidPhone();
		a.powerOn();
	}

}
