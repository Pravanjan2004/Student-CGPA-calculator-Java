import java.util.List;

public class StudentService {

    // Converts Letter Grades to 10-point scale values
    public double convertToPoints(String letter) {
        switch (letter.toUpperCase()) {
            case "O": return 10.0;
            case "E": return 9.0;
            case "A": return 8.0;
            case "B": return 7.0;
            case "C": return 6.0;
            case "F": return 0.0;
            default: return -1.0; // Signal for invalid input
        }
    }

    // Calculates the final CGPA average
    public double calculateCGPA(List<Double> points) {
        if (points.isEmpty()) return 0.0;
        
        double sum = 0;
        for (double p : points) {
            sum += p;
        }
        return sum / points.size();
    }

    // Returns a performance status
    public String getStatus(double cgpa) {
        return (cgpa >= 6.0) ? "PASS" : "FAIL";
    }
}