package ThisKeyword;

public class Course {
	static String courseName;
	static String courseCode;
	int enrollmentLimit;
	

	public Course(String CourseName) {
	
		this(courseName,"UNSET", 100);
	}
	
	public Course(String courseName, String CourseCode) {
		this(courseName,courseCode,100);
	}
	
	
	public Course(String courseName, String courseCode,int enrollmentLimit) {
		this.courseName=courseName;
		this.courseCode = courseCode;
		this.enrollmentLimit= enrollmentLimit;
		
	}
	
	public void displayDetails() {
		System.out.println("Course NAme: " + courseName);
		System.out.println("Course code: " + courseCode);
		System.out.println("EnrollmentLimit: " + enrollmentLimit);
	}
	
}
