import java.util.Objects;

/** Immutable-name student record holding a single grade (0-100). */
public class Student {
    private final int id;
    private final String name;
    private double grade;

    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = Objects.requireNonNull(name);
        setGrade(grade);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getGrade() { return grade; }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.grade = grade;
    }

    /** Letter grade derived from the numeric score. */
    public String getLetterGrade() {
        if (grade >= 90) return "A";
        if (grade >= 80) return "B";
        if (grade >= 70) return "C";
        if (grade >= 60) return "D";
        return "F";
    }
}
