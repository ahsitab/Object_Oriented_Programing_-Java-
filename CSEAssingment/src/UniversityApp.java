import java.util.*;
import java.util.ArrayList;

public class UniversityApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();
        ArrayList<Course> courseList = new ArrayList<>();
        ArrayList<Faculty> facultyList = new ArrayList<>();

        while (true) {
            System.out.println("Main Menu:");
            System.out.println("a. Add");
            System.out.println("b. Delete");
            System.out.println("c. Update");
            System.out.println("d. Print");
            System.out.println("e. Search");
           

            String choice = scanner.nextLine();

            switch (choice) {
                case "a":
                    System.out.println("Add Menu:");
                    System.out.println("1. Add a Student");
                    System.out.println("2. Add a Course");
                    System.out.println("3. Add a Faculty");
                    String addOption = scanner.nextLine();

                    switch (addOption) {
                        case "1":
                            System.out.println("Enter student ID:");
                            int studentId = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Enter student name:");
                            String studentName = scanner.nextLine();
                            System.out.println("Enter student CGPA:");
                            double studentCGPA = scanner.nextDouble();
                            scanner.nextLine();

                            Student newStudent = new Student(studentId, studentName, studentCGPA);
                            studentList.add(newStudent);
                            System.out.println("Student added.");
                            break;
                        case "2":
                            System.out.println("Enter course ID:");
                            String courseId = scanner.nextLine();
                            System.out.println("Enter course title:");
                            String courseTitle = scanner.nextLine();
                            System.out.println("Enter course credit:");
                            double credit = scanner.nextDouble();
                            scanner.nextLine();

                            Course newCourse = new Course(courseId, courseTitle, credit);
                            courseList.add(newCourse);
                            System.out.println("Course added.");
                            break;
                        case "3":
                            System.out.println("Enter faculty ID:");
                            int facultyId = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Enter faculty name:");
                            String facultyName = scanner.nextLine();
                            System.out.println("Enter faculty position:");
                            String facultyPosition = scanner.nextLine();

                            Faculty newFaculty = new Faculty(facultyId, facultyName, facultyPosition);
                            facultyList.add(newFaculty);
                            System.out.println("Faculty added.");
                            break;
                        default:
                            System.out.println("Invalid option. Please select a valid option.");
                    }
                    break;
                case "b":
                    System.out.println("Delete Menu:");
                    System.out.println("1. Delete a Student");
                    System.out.println("2. Delete a Course");
                    System.out.println("3. Delete a Faculty");
                    String deleteOption = scanner.nextLine();

                    switch (deleteOption) {
                        case "1":
                            System.out.println("Enter student ID to delete:");
                            int studentIdToDelete = scanner.nextInt();
                            scanner.nextLine();
                            boolean studentRemoved = false;
                            for (Student student : studentList) {
                                if (student.getStudentId() == studentIdToDelete) {
                                    studentList.remove(student);
                                    studentRemoved = true;
                                    System.out.println("Student with ID " + studentIdToDelete + " deleted.");
                                    break;
                                }
                            }
                            if (!studentRemoved) {
                                System.out.println("Student not found with ID " + studentIdToDelete);
                            }
                            break;
                        case "2":
                            System.out.println("Enter course ID to delete:");
                            String courseIdToDelete = scanner.nextLine();
                            boolean courseRemoved = false;
                            for (Course course : courseList) {
                                if (course.getCourseId().equals(courseIdToDelete)) {
                                    courseList.remove(course);
                                    courseRemoved = true;
                                    System.out.println("Course with ID " + courseIdToDelete + " deleted.");
                                    break;
                                }
                            }
                            if (!courseRemoved) {
                                System.out.println("Course not found with ID " + courseIdToDelete);
                            }
                            break;
                        case "3":
                            System.out.println("Enter faculty ID to delete:");
                            int facultyIdToDelete = scanner.nextInt();
                            scanner.nextLine();
                            boolean facultyRemoved = false;
                            for (Faculty faculty : facultyList) {
                                if (faculty.getFacultyId() == facultyIdToDelete) {
                                    facultyList.remove(faculty);
                                    facultyRemoved = true;
                                    System.out.println("Faculty with ID " + facultyIdToDelete + " deleted.");
                                    break;
                                }
                            }
                            if (!facultyRemoved) {
                                System.out.println("Faculty not found with ID " + facultyIdToDelete);
                            }
                            break;
                        default:
                            System.out.println("Invalid option. Please select a valid option.");
                    }
                    break;
                case "c":
                    System.out.println("Update Menu:");
                    System.out.println("1. Update a Student");
                    System.out.println("2. Update a Course");
                    System.out.println("3. Update a Faculty");
                    String updateOption = scanner.nextLine();

                    switch (updateOption) {
                        case "1":
                            System.out.println("Enter student ID to update:");
                            int studentIdToUpdate = scanner.nextInt();
                            scanner.nextLine();
                            Student studentToUpdate = null;
                            for (Student student : studentList) {
                                if (student.getStudentId() == studentIdToUpdate) {
                                    studentToUpdate = student;
                                    break;
                                }
                            }
                            if (studentToUpdate != null) {
                                System.out.println("Enter updated student name:");
                                String updatedName = scanner.nextLine();
                                System.out.println("Enter updated student CGPA:");
                                double updatedCGPA = scanner.nextDouble();
                                scanner.nextLine();
                                studentToUpdate.setStudentName(updatedName);
                                studentToUpdate.setStudentName(updatedCGPA);
                                System.out.println("Student updated.");
                            } else {
                                System.out.println("Student not found with ID " + studentIdToUpdate);
                            }
                            break;
                        case "2":
                            System.out.println("Enter course ID to update:");
                            String courseIdToUpdate = scanner.nextLine();
                            Course courseToUpdate = null;
                            for (Course course : courseList) {
                                if (course.getCourseId().equals(courseIdToUpdate)) {
                                    courseToUpdate = course;
                                    break;
                                }
                            }
                            if (courseToUpdate != null) {
                                System.out.println("Enter updated course title:");
                                String updatedTitle = scanner.nextLine();
                                System.out.println("Enter updated course credit:");
                                double updatedCredit = scanner.nextDouble();
                                scanner.nextLine();
                                courseToUpdate.setCourseTitle(updatedTitle);
                                courseToUpdate.setCredit(updatedCredit);
                                System.out.println("Course updated.");
                            } else {
                                System.out.println("Course not found with ID " + courseIdToUpdate);
                            }
                            break;
                        case "3":
                            System.out.println("Enter faculty ID to update:");
                            int facultyIdToUpdate = scanner.nextInt();
                            scanner.nextLine();
                            Faculty facultyToUpdate = null;
                            for (Faculty faculty : facultyList) {
                                if (faculty.getFacultyId() == facultyIdToUpdate) {
                                    facultyToUpdate = faculty;
                                    break;
                                }
                            }
                            if (facultyToUpdate != null) {
                                System.out.println("Enter updated faculty name:");
                                String updatedName = scanner.nextLine();
                                System.out.println("Enter updated faculty position:");
                                String updatedPosition = scanner.nextLine();
                                facultyToUpdate.setFacultyName(updatedName);
                                
                                System.out.println("Faculty updated.");
                            } else {
                                System.out.println("Faculty not found with ID " + facultyIdToUpdate);
                            }
                            break;
                        default:
                            System.out.println("Invalid option. Please select a valid option.");
                    }
                    break;
                case "d":
                    System.out.println("Print Menu:");
                    System.out.println("1. Print all students");
                    System.out.println("2. Print all courses");
                    System.out.println("3. Print all faculties");
                    System.out.println("4. Print information of a student");
                    System.out.println("5. Print information of a course");
                    System.out.println("6. Print information of a faculty");
                    System.out.println("7. Print student list and faculty information of a course");
                    System.out.println("8. Print courses taken by a student");
                    String printOption = scanner.nextLine();

                    switch (printOption) {
                        case "1":
                            System.out.println("List of Students:");
                            for (Student student : studentList) {
                                System.out.println(student);
                            }
                            break;
                        case "2":
                            System.out.println("List of Courses:");
                            for (Course course : courseList) {
                                System.out.println(course);
                            }
                            break;
                        case "3":
                            System.out.println("List of Faculties:");
                            for (Faculty faculty : facultyList) {
                                System.out.println(faculty);
                            }
                            break;
                        case "4":
                            System.out.println("Enter student ID:");
                            int searchStudentId = scanner.nextInt();
                            scanner.nextLine();
                            for (Student student : studentList) {
                                if (student.getStudentId() == searchStudentId) {
                                    System.out.println(student);
                                    break;
                                }
                            }
                            break;
                        case "5":
                            System.out.println("Enter course ID:");
                            String searchCourseId = scanner.nextLine();
                            for (Course course : courseList) {
                                if (course.getCourseId().equals(searchCourseId)) {
                                    System.out.println(course);
                                    break;
                                }
                            }
                            break;
                        case "6":
                            System.out.println("Enter faculty ID:");
                            int searchFacultyId = scanner.nextInt();
                            scanner.nextLine();
                            for (Faculty faculty : facultyList) {
                                if (faculty.getFacultyId() == searchFacultyId) {
                                    System.out.println(faculty);
                                    break;
                                }
                            }
                            break;
                        case "7":
                            System.out.println("Enter course ID:");
                            String courseID = scanner.nextLine();
                            for (Course course : courseList) {
                                if (course.getCourseId().equals(courseID)) {
                                    System.out.println("Course Info: " + course);
                                    System.out.println("Student List: ");
                                    for (Student student : course.getStudentList()) {
                                        System.out.println(student);
                                    }
                                    System.out.println("Faculty Info: " + course.getFaculty());
                                    break;
                                }
                            }
                            break;
                        case "8":
                            System.out.println("Enter student ID:");
                            int studentID = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Courses taken by the student:");
                            for (Student student : studentList) {
                                if (student.getStudentId() == studentID) {
                                    for (Course course : student.getCoursesTaken()) {
                                        System.out.println(course);
                                    }
                                    break;
                                }
                            }
                            break;
                        default:
                            System.out.println("Invalid option. Please select a valid option.");
                    }
                    break;
                case "e":
                    // Sub-menu for 'Search' option
                    System.out.println("Search Menu:");
                    System.out.println("1. Search a Student");
                    System.out.println("2. Search a Course");
                    System.out.println("3. Search a Faculty");
                    System.out.println("4. Search whether a student takes a course");
                    System.out.println("5. Search whether a faculty teaches a course");
                    System.out.println("6. Search courses taken by a student");
                    System.out.println("7. Search courses taught by a faculty");
                    String searchOption = scanner.nextLine();

                    switch (searchOption) {
                        case "1":
                            // Search a Student by ID
                            System.out.println("Enter student ID to search:");
                            int searchStudentId = scanner.nextInt();
                            scanner.nextLine();
                            boolean studentFound = false;
                            for (Student student : studentList) {
                                if (student.getStudentId() == searchStudentId) {
                                    System.out.println(student);
                                    studentFound = true;
                                    break;
                                }
                            }
                            if (!studentFound) {
                                System.out.println("Student not found with ID " + searchStudentId);
                            }
                            break;
                        case "2":
                            // Search a Course by ID
                            System.out.println("Enter course ID to search:");
                            String searchCourseId = scanner.nextLine();
                            boolean courseFound = false;
                            for (Course course : courseList) {
                                if (course.getCourseId().equals(searchCourseId)) {
                                    System.out.println(course);
                                    courseFound = true;
                                    break;
                                }
                            }
                            if (!courseFound) {
                                System.out.println("Course not found with ID " + searchCourseId);
                            }
                            break;
                        case "3":
                            // Search a Faculty by ID
                            System.out.println("Enter faculty ID to search:");
                            int searchFacultyId = scanner.nextInt();
                            scanner.nextLine();
                            boolean facultyFound = false;
                            for (Faculty faculty : facultyList) {
                                if (faculty.getFacultyId() == searchFacultyId) {
                                    System.out.println(faculty);
                                    facultyFound = true;
                                    break;
                                }
                            }
                            if (!facultyFound) {
                                System.out.println("Faculty not found with ID " + searchFacultyId);
                            }
                            break;
                        case "4":
                            // Search whether a student takes a course
                            System.out.println("Enter student ID:");
                            int studentIDToSearch = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Enter course ID:");
                            String courseIDToSearch = scanner.nextLine();
                            boolean studentCourseFound = false;
                            for (Student student : studentList) {
                                if (student.getStudentId() == studentIDToSearch) {
                                    for (Course course : student.getCoursesTaken()) {
                                        if (course.getCourseId().equals(courseIDToSearch)) {
                                            System.out.println("Student with ID " + studentIDToSearch +
                                                    " takes the course with ID " + courseIDToSearch);
                                            studentCourseFound = true;
                                            break;
                                        }
                                    }
                                    break;
                                }
                            }
                            if (!studentCourseFound) {
                                System.out.println("Student with ID " + studentIDToSearch +
                                        " does not take the course with ID " + courseIDToSearch);
                            }
                            break;
                        case "5":
                            // Search whether a faculty teaches a course
                            System.out.println("Enter faculty ID:");
                            int facultyIDToSearch = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Enter course ID:");
                            String courseIDToSearchForFaculty = scanner.nextLine();
                            boolean facultyTeachesCourseFound = false;
                            for (Faculty faculty : facultyList) {
                                if (faculty.getFacultyId() == facultyIDToSearch) {
                                    if (faculty.teachesCourse(courseIDToSearchForFaculty)) {
                                        System.out.println("Faculty with ID " + facultyIDToSearch +
                                                " teaches the course with ID " + courseIDToSearchForFaculty);
                                        facultyTeachesCourseFound = true;
                                    } else {
                                        System.out.println("Faculty with ID " + facultyIDToSearch +
                                                " does not teach the course with ID " + courseIDToSearchForFaculty);
                                    }
                                    break;
                                }
                            }
                            if (!facultyTeachesCourseFound) {
                                System.out.println("Faculty not found with ID " + facultyIDToSearch);
                            }
                            break;
                        case "6":
                            // Search courses taken by a student
                            System.out.println("Enter student ID:");
                            int studentIDToSearchCourses = scanner.nextInt();
                            scanner.nextLine();
                            boolean studentCoursesFound = false;
                            for (Student student : studentList) {
                                if (student.getStudentId() == studentIDToSearchCourses) {
                                    System.out.println("Courses taken by student with ID " + studentIDToSearchCourses + ":");
                                    for (Course course : student.getCoursesTaken()) {
                                        System.out.println(course);
                                    }
                                    studentCoursesFound = true;
                                    break;
                                }
                            }
                            if (!studentCoursesFound) {
                                System.out.println("Student not found with ID " + studentIDToSearchCourses);
                            }
                            break;
                        case "7":
                            // Search courses taught by a faculty
                            System.out.println("Enter faculty ID:");
                            int facultyIDToSearchCourses = scanner.nextInt();
                            scanner.nextLine();
                            boolean facultyCoursesFound = false;
                            for (Faculty faculty : facultyList) {
                                if (faculty.getFacultyId() == facultyIDToSearchCourses) {
                                    System.out.println("Courses taught by faculty with ID " + facultyIDToSearchCourses + ":");
                                    for (Course course : courseList) {
                                        if (faculty.teachesCourse(course.getCourseId())) {
                                            System.out.println(course);
                                        }
                                    }
                                    facultyCoursesFound = true;
                                    break;
                                }
                            }
                            if (!facultyCoursesFound) {
                                System.out.println("Faculty not found with ID " + facultyIDToSearchCourses);
                            }
                            break;
                        default:
                            System.out.println("Invalid option. Please select a valid option.");
                            break;
                    }
                    break;

               
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}
