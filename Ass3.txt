import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

class Student {
    String name;
    int rollNo;
    double[] marks;
    double total;
    double average;
    char grade;

    public Student(String name, int rollNo, double[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
        calculateMetrics();
    }

    private void calculateMetrics() {
        total = 0;
        for (double m : marks) {
            total += m;
        }
        average = total / marks.length;

        if (average >= 90) grade = 'A';
        else if (average >= 75) grade = 'B';
        else if (average >= 60) grade = 'C';
        else if (average >= 40) grade = 'D';
        else grade = 'F';
    }

    public void display() {
        System.out.printf("Roll No: %d | Name: %-12s | Total: %.1f | Avg: %.2f%% | Grade: %c\n",
                rollNo, name, total, average, grade);
    }
}

public class ASS3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int s = scanner.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            scanner.nextLine(); // clear buffer
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Roll No: ");
            int rollNo = scanner.nextInt();

            double[] marks = new double[s];
            System.out.println("Enter marks for " + s + " subjects:");
            for (int j = 0; j < s; j++) {
                marks[j] = scanner.nextDouble();
            }
            students[i] = new Student(name, rollNo, marks);
        }

        int choice;
        do {
            System.out.println("\n========================================");
            System.out.println("     STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Display All Student Details");
            System.out.println("2. View Ranked Leaderboard");
            System.out.println("3. Exit");
            System.out.println("========================================");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- All Student Records ---");
                    for (Student st : students) {
                        st.display();
                    }
                    break;

                case 2:
                    // Sort students by total marks descending for leaderboard
                    Student[] ranked = students.clone();
                    Arrays.sort(ranked, Comparator.comparingDouble(o -> -o.total));

                    System.out.println(".... LEADERBOARD....");
                    for (int i = 0; i < ranked.length; i++) {
                        System.out.printf("Rank %d: %-12s (Total: %.1f | Avg: %.2f%% | Grade: %c)\n",
                                (i + 1), ranked[i].name, ranked[i].total, ranked[i].average, ranked[i].grade);
                    }
                    break;

                case 3:
                    System.out.println("Exiting program. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);

        scanner.close();
    }
}