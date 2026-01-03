package JavaConstructors;

public class CCMain {
	public static void main(String[] args) {
		CopyConstructors original = new CopyConstructors("The power of conscious mind", 300);
		original.displayDetails();
		CopyConstructors copiedBook = new CopyConstructors(original);
		copiedBook.displayDetails();
		
		copiedBook.pages = 350;
		copiedBook.displayDetails();
		
		
		
	}
}
