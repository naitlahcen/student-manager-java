import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student hinzugefügt: " + s.getName());
    }

    public void listStudents() {
        System.out.println("----- Studentenliste -----");
        for (Student s : students) {
            System.out.println(s);
        }
    }
    public void removeStudentByName(String name) {
        students.removeIf(s -> s.getName().equalsIgnoreCase(name));
        System.out.println("Falls vorhanden, Student gelöscht: " + name);
    }
}
