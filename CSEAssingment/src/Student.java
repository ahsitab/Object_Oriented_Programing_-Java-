import java.util.ArrayList;

public class Student {
    private int studentId;
    private String studentName;
    private double studentCGPA;

    public Student() {
        // Default constructor
    }

    public Student(int studentId, String studentName, double studentCGPA) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentCGPA = studentCGPA;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId + ", Name: " + studentName + ", CGPA: " + studentCGPA;
    }

	public int getStudentId() {
		return studentId;
	}

	public void setStudentName(String updatedName) {
		
	}

	public void setStudentName(double updatedCGPA) {
		
	}

	public Course[] getCoursesTaken() {
		return null;
	}
}