import java.util.Scanner;

public class ASS2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int numSubjects = scanner.nextInt();

        double[][] marks = new double[numStudents][numSubjects];

        // Input marks
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + ": ");
            for (int j = 0; j < numSubjects; j++) {
                System.out.print("  Subject " + (j + 1) + ": ");
                marks[i][j] = scanner.nextDouble();
            }
        }

        int choice;
        do {
            System.out.println("....STUDENT MARKS ANALYZER SYSTEM....");
            System.out.println("1. Student-wise Totals & Averages");
            System.out.println("2. Find Highest Scorer");
            System.out.println("3. Find Lowest Scorer");
            System.out.println("4. Display All Marks");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Student-wise Totals & Averages ---");
                    for (int i = 0; i < numStudents; i++) {
                        double total = 0;
                        for (int j = 0; j < numSubjects; j++) {
                            total += marks[i][j];
                        }
                        double avg = total / numSubjects;
                        System.out.printf("Student %d -> Total: %.2f | Average: %.2f%%\n", (i + 1), total, avg);
                    }
                    break;

                case 2:
                    double maxTotal = -1;
                    int bestStudent = 0;
                    for (int i = 0; i < numStudents; i++) {
                        double total = 0;
                        for (int j = 0; j < numSubjects; j++) {
                            total += marks[i][j];
                        }
                        if (total > maxTotal) {
                            maxTotal = total;
                            bestStudent = i + 1;
                        }
                    }
                    System.out.printf("\nHighest Scorer: Student %d with Total: %.2f (Avg: %.2f%%)\n",
                            bestStudent, maxTotal, (maxTotal / numSubjects));
                    break;

                case 3:
                    double minTotal = Double.MAX_VALUE;
                    int lowStudent = 0;
                    for (int i = 0; i < numStudents; i++) {
                        double total = 0;
                        for (int j = 0; j < numSubjects; j++) {
                            total += marks[i][j];
                        }
                        if (total < minTotal) {
                            minTotal = total;
                            lowStudent = i + 1;
                        }
                    }
                    System.out.printf("\nLowest Scorer: Student %d with Total: %.2f (Avg: %.2f%%)\n",
                            lowStudent, minTotal, (minTotal / numSubjects));
                    break;

                case 4:
                    System.out.println("\n--- All Student Marks ---");
                    for (int i = 0; i < numStudents; i++) {
                        System.out.print("Student " + (i + 1) + ": ");
                        for (int j = 0; j < numSubjects; j++) {
                            System.out.print(marks[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 5:
                    System.out.println("Exiting program. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}