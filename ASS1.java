import java.util.Scanner;

public class ASS1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Categories: 0 -> Food, 1 -> Travel, 2 -> Shopping, 3 -> Other
        String[] categories = {"Food", "Travel", "Shopping", "Other"};
        int numCategories = categories.length;

        System.out.print("Enter number of days: ");
        int numDays = scanner.nextInt();

        // 2D array: rows = days, columns = categories
        double[][] expenses = new double[numDays][numCategories];

        // Input expenses
        for (int i = 0; i < numDays; i++) {
            System.out.println("\nDay: " + (i + 1));
            for (int j = 0; j < numCategories; j++) {
                System.out.print(categories[j] + ": ");
                expenses[i][j] = scanner.nextDouble();
            }
        }

        int choice;
        do {
            System.out.println("...EXPENSE TRACKER...");
            System.out.println("1. Category-wise Totals");
            System.out.println("2. Highest Expense Day");
            System.out.println("3. Lowest Expense Day");
            System.out.println("4. Display Daily Expenses");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nCategory-wise Totals:");
                    for (int j = 0; j < numCategories; j++) {
                        double catTotal = 0;
                        for (int i = 0; i < numDays; i++) {
                            catTotal += expenses[i][j];
                        }
                        System.out.println(categories[j] + ": " + catTotal);
                    }
                    break;

                case 2:
                    double maxDayExpense = -1;
                    int highestDay = 0;
                    for (int i = 0; i < numDays; i++) {
                        double dayTotal = 0;
                        for (int j = 0; j < numCategories; j++) {
                            dayTotal += expenses[i][j];
                        }
                        if (dayTotal > maxDayExpense) {
                            maxDayExpense = dayTotal;
                            highestDay = i + 1;
                        }
                    }
                    System.out.println("\nHighest Expense Day: Day " + highestDay);
                    System.out.println("Total Expense      : " + maxDayExpense);
                    break;

                case 3:
                    double minDayExpense = Double.MAX_VALUE;
                    int lowestDay = 0;
                    for (int i = 0; i < numDays; i++) {
                        double dayTotal = 0;
                        for (int j = 0; j < numCategories; j++) {
                            dayTotal += expenses[i][j];
                        }
                        if (dayTotal < minDayExpense) {
                            minDayExpense = dayTotal;
                            lowestDay = i + 1;
                        }
                    }
                    System.out.println("\nLowest Expense Day : Day " + lowestDay);
                    System.out.println("Total Expense      : " + minDayExpense);
                    break;

                case 4:
                    System.out.println("\n--- All Daily Expenses ---");
                    for (int i = 0; i < numDays; i++) {
                        System.out.print("Day " + (i + 1) + " -> ");
                        for (int j = 0; j < numCategories; j++) {
                            System.out.print(categories[j] + ": " + expenses[i][j] + "  ");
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