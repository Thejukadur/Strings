package JAVA_REVISION;

public class patternProgramming {
	public static void main(String[] args) {
		// Diamond Star printing
		/*for(int i = 1; i <= 5; i++) {
		      for(int k = 4; k >= i; k--) {
		          System.out.print("-");
		      }
		      for(int j = 1; j <= i; j++) {
		          System.out.print("*" + " ");
		      }
		      System.out.println();
		  }
		  
		  for(int i = 2; i <= 5; i++) {
		      for(int k = 2; k <= i; k++) {
		          System.out.print("-");
		          
		      }
		      for(int j = 5; j>=i; j--) {
		          System.out.print("*" + " ");
		      }
		      System.out.println();
		  }*/
		// hallow Square star printing
		/*for(int i = 1; i <= 5; i++) {
			
			for(int j = 5; j >= 1; j--) {
				if(j == 5 || j == 1 || i == 1 || i == 5 ) {
				System.out.print("*" + " ");
			} else {
				System.out.print("-" + " ");
			}
			}
			System.out.println();
		
		
	}*/
		
		//A,BB.CCC,DDDD,CCC,BB,A
		/*int letter = 65;
		for(int i = 0; i<= 3; i++) {
			for(int j = 0; j <= i; j++) {
				System.out.print((char)(letter+i));
			}
			System.out.println();
		}
		
		for(int i = 2; i >= 0; i--) {
			for(int j = 0; j<= i; j++) {
				System.out.print((char)(letter+i));
			}
			System.out.println();
		}*/
	}

}
