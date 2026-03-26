import college.student.Student;
import college.faculty.Faculty;

public class MainApp {
    public static void main(String[] args) {
        Student s = new Student();
        Faculty f = new Faculty();

        s.displayStudent("Divya", 101);
        f.displayFaculty("Dr. Sharma", "Java");
    }
}