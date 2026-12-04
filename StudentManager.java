import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
            System.out.println("--------------------");
        }
    }

    // Search Student
    public Student searchStudent(int studentId) {

        for (Student s : students) {
            if (s.getStudentId() == studentId) {
                return s;
            }
        }

        return null;
    }

    // Update Student
    public void updateStudent(int studentId, String name, int age) {

        Student s = searchStudent(studentId);

        if (s != null) {
            s.setName(name);
            s.setAge(age);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Delete Student
    public void deleteStudent(int studentId) {

        Student s = searchStudent(studentId);

        if (s != null) {
            students.remove(s);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Get all students for file storage
    public ArrayList<Student> getAllStudents() {
        return students;
    }
    public void setAllStudents(ArrayList<Student> students) {
        this.students = students;
    }
}
