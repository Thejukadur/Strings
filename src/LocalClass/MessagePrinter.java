package LocalClass;

public class MessagePrinter {
	void printMessage(String message) {
		class Printer {
			void display() {
				System.out.println("Message to be printed is " + message);
			}
		}
		Printer p = new Printer();
		p.display();
	}

}
