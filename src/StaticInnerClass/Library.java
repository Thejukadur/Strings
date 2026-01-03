package StaticInnerClass;

public class Library {
	private String libraryname = "CityLibrary";
	
	static class Book {
		private String bookTitle;

		public Book(String bookTitle) {
			super();
			this.bookTitle = bookTitle;
		}
		
		public void displayBookTitle() {
			System.out.println("Book title is " + bookTitle);
		}
	}
}
