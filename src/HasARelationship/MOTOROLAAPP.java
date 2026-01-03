package HasARelationship;



public class MOTOROLAAPP {
	public static void main(String[] args) {
		Mobile mobile = new Mobile("Samsung", 52000);
		System.out.println(mobile.brand + " " + mobile.cost);
		System.out.println(mobile.os.name + " " + mobile.os.version);
		mobile.os.operate();
		Charger charger = new Charger("MOTOROLA", 32);
		mobile.ref = charger;
		System.out.println(mobile.ref.brand + " " + mobile.ref.cost);
		mobile.ref.charge();
		mobile = null;
		System.out.println(charger.brand + "  " + charger.cost);
		
	}

}
