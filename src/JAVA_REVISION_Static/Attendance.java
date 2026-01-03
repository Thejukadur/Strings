package JAVA_REVISION_Static;

public class Attendance {
	static int totalAttendance = 0;
	
	int classAttendance;
	
	public void markAttendance() {
		classAttendance++;
		totalAttendance++;
	}
	
	public void displayAttendance() {
		System.out.println(totalAttendance);
		System.out.println(classAttendance);
	}

}
