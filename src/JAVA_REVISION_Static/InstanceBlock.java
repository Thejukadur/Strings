package JAVA_REVISION_Static;

public class InstanceBlock {
	String title;
	int edition;
	
	{
		System.out.println("Instalizing a new edition of a book.");
		edition = 1;
		
		
	}
	
	public void display() {
	
		System.out.println("Title " + title + " , Edition " + edition);
	}
}
