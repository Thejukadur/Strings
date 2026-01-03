package LocalClass;

public class CoubntManager {
	void countUp(int maxCount) {
		class Counter {
			void count() {
					for(int i = 1; i <= maxCount; i++) {
						System.out.println(i);
					}
				}
		}
				Counter c = new Counter();
					c.count();
			
	}
}
	
