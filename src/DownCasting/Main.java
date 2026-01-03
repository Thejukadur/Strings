package DownCasting;



public class Main {
	public static void main(String[] args) {
		Media m = new Video();
		m.play();
		Media m1 = new Photo();
		m1.play();
		
		if(m instanceof Video) {
			((Video) m).adjustQuality();
		}
		
		if(m1 instanceof Photo)  {
			((Photo) m1).applyFilter();
		}
	}

}
