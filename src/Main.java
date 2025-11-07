public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student("Ali", 23, "Informatik"));
        manager.addStudent(new Student("Benedikt", 22, "Wirtschaftsinformatik"));
        manager.addStudent(new Student("Sarah", 22, "Wirtschaftsinformatik"));
        manager.addStudent(new Student("Nour-eddine", 21, "Wirtschaftsinformatik"));
        manager.addStudent(new Student("Lukas ", 22, "Informatik"));
        manager.addStudent(new Student("karla", 23, "Informatik"));
        manager.addStudent(new Student("Petra", 23, "Informatik"));

        manager.listStudents();
        manager.removeStudentByName("Ali");
        manager.listStudents();
    }
}
