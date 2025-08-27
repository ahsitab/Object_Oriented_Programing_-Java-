import java.util.ArrayList;

public class Course {
    private String courseId;
    private String courseTitle;
    private double credit;
    private ArrayList<Student> studentList;
    private Faculty faculty;

    public Course() {
        studentList = new ArrayList<>();
    }

    public Course(String courseId, String courseTitle, double credit) {
        this();
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.credit = credit;
    }

    public void addStudent(Student student) {
        studentList.add(student);
    }

    public void dropStudent(int studentId) {
    }

    public void addFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public String toString() {
        return "Course ID: " + courseId + ", Title: " + courseTitle + ", Credit: " + credit;
    }

	public Object getCourseId() {
		return courseId;
	}

	public void setCourseTitle(String updatedTitle) {
		
	}

	public void setCredit(double updatedCredit) {
		
	}

	public Student[] getStudentList() {
		return null;
	}

	public String getFaculty() {
		return null;
	}
}