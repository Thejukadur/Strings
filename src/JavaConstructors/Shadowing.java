package JavaConstructors;

public class Shadowing {
	String productName;
	double productPrice;
	String productCategory;
	
	public Shadowing(String productName, double productPrice, String productCategory) {
		this.productName = productName;
		this.productPrice = productPrice;
		this.productCategory = productCategory;
	}
		
	public void displayDetails() {
		System.out.println(productName);
		System.out.println(productPrice);
		System.out.println(productCategory);
	}
	}


