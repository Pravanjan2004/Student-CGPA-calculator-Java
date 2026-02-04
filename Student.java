import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private List<Double> gradePoints;

    public Student(String name) {
        this.name = name;
        this.gradePoints = new ArrayList<>();
    }

    public String getName() { return name; }
    public List<Double> getGradePoints() { return gradePoints; }

    public void addGradePoint(double point) {
        this.gradePoints.add(point);
    }
}