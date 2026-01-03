package JavaConstructors;

public class ConstructorOverloading {
  public ConstructorOverloading() {
	  System.out.println("Hello, my name is theju");
  }
  public ConstructorOverloading(String message) {
	  System.out.println(message);
	  
  }
  public ConstructorOverloading(String message, int orderedNoCups) {
	  System.out.println(message);
	  System.out.println(orderedNoCups);
  }
}
