import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();

        //System.out.println("================================");
        System.out.println("   STUDENT CGPA CALCULATOR (10.0)");
        //System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        Student student = new Student(name);

        System.out.print("Enter total number of subjects: ");
        int totalSubjects = scanner.nextInt();

        int count = 1;
        while (count <= totalSubjects) {
            System.out.print("Enter Grade for Subject " + count + " (O, E, A, B, C, F): ");
            String gradeLetter = scanner.next();

            double points = service.convertToPoints(gradeLetter);

            if (points != -1.0) {
                student.addGradePoint(points);
                count++;
            } else {
                System.out.println(">> Invalid Grade! Use O, E, A, B, C, or F.");
            }
        }

        // Processing
        double finalCgpa = service.calculateCGPA(student.getGradePoints());
        String status = service.getStatus(finalCgpa);

        // Output Report
        System.out.println("\n--- FINAL GRADE REPORT ---");
        System.out.println("Student Name : " + student.getName());
        System.out.printf("Final CGPA   : %.2f / 10.0\n", finalCgpa);
        System.out.println("Final Status : " + status);
        System.out.println("--------------------------");

        scanner.close();
    }
}