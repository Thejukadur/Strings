package LocalClass;

public class Book {
	void OrganiseBook() {
		class Book1 {
			String bookTitle;

			public Book1(String bookTitle) {
				super();
				this.bookTitle = bookTitle;
			}
			
			void display() {
				System.out.println("Book with the name is " + bookTitle);
			}
		}
		Book1 b = new Book1("GettingJob");
		b.display();
	}
}
