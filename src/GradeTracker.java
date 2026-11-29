import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Business logic for managing students and computing grade statistics. */
public class GradeTracker {
    private final List<Student> students = new ArrayList<>();
    private int nextId = 1;

    public Student addStudent(String name, double grade) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        Student student = new Student(nextId++, name.trim(), grade);
        students.add(student);
        return student;
    }

    public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    public void updateGrade(int id, double grade) {
        Student student = findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No student with ID " + id + "."));
        student.setGrade(grade);
    }

    public void removeStudent(int id) {
        if (!students.removeIf(s -> s.getId() == id)) {
            throw new IllegalArgumentException("No student with ID " + id + ".");
        }
    }

    public List<Student> getStudents() {
        return List.copyOf(students);
    }

    public boolean isEmpty() { return students.isEmpty(); }

    public double average() {
        return students.stream().mapToDouble(Student::getGrade).average().orElse(0);
    }

    public Optional<Student> highest() {
        return students.stream().max(Comparator.comparingDouble(Student::getGrade));
    }

    public Optional<Student> lowest() {
        return students.stream().min(Comparator.comparingDouble(Student::getGrade));
    }
}
