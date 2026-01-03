package JavaConstructors;

public class CopyConstructors {
	String title;
	int pages;
	 
	public CopyConstructors(String title, int pages) {
		this.title = title;
		this.pages = pages;
	}
		
	//copy constructor
		
		public CopyConstructors(CopyConstructors another) {
			this.title = another.title;
			this.pages  = another.pages;
		}
		
		public void displayDetails() {
			System.out.println("Book title: " + title);
			System.out.println("Book pages: " + pages);
		
	
	}
}
