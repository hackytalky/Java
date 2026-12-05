package library.com;

class Course {
	private String courseName;
	private String[] students = new String[100];
	private int numberOfStudents;
	
	public Course(String courseName) {
		this.courseName = courseName;
	}
	public void addStudent(String student) {
		students[numberOfStudents] = student;
		numberOfStudents++;
	}
	public String[] getStudents() {
		return students;
	}
	public int getNumberOfStudents() {
		return numberOfStudents;
	}
	public String getCourseName() {
		return courseName;
	}
}
public class TestCourse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Course course1 = new Course("Data Structures");
		Course course2 = new Course("Database Systems");
		
		course1.addStudent("Petter");
		course1.addStudent("Jackson");
		course1.addStudent("Anne Ken");
		
		course2.addStudent("Jones");
		course2.addStudent("Patrick");
		
		System.out.println("Number of students in course1: " + course1.getNumberOfStudents());
		String[] students = course1.getStudents();
		for(int i = 0;i<course1.getNumberOfStudents();i++) {
			System.out.print(students[i] + ", ");
		}
		
		System.out.println();
		System.out.print("Number of students in course2: " + course2.getNumberOfStudents());
	}

}
