import java.util.Scanner;

class Bank {
    static int bal;
    static boolean sy;

    static void deposit(int a) {
        if (sy) {
            synchronized (Bank.class) {
                bal += a;
            }
        } else {
            bal += a;
        }
    }

    static void withdraw(int a) {
        if (sy) {
            synchronized (Bank.class) {
                if (bal >= a) {
                    bal -= a;
                }
            }
        } else {
            if (bal >= a) {
                bal -= a;
            }
        }
    }

    static void run(boolean s) throws InterruptedException {
        bal = 1000;
        sy = s;
        Thread[] t = new Thread[4];

        for (int i = 0; i < 4; i++) {
            int k = i;
            t[i] = new Thread(() -> {
                for (int j = 0; j < 10000; j++) {
                    if (k < 2) {
                        deposit(10);
                    } else {
                        withdraw(5);
                    }
                }
            });
            t[i].start();
        }

        for (int i = 0; i < 4; i++) {
            t[i].join();
        }

        String mode = s ? "With Synchronization   " : "Without Synchronization";
        System.out.println(mode + " -> Final Balance: " + bal);
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner s = new Scanner(System.in);
        int c = 0;

        while (c != 4) {
            System.out.println("\n1. Without Sync  2. With Sync  3. Compare  4. Exit");
            System.out.print("Enter choice: ");

            if (!s.hasNextInt()) {
                System.out.println("Invalid input! Enter a number (1-4).");
                s.next();
                continue;
            }
            c = s.nextInt();

            if (c == 1) {
                run(false);
            } else if (c == 2) {
                run(true);
            } else if (c == 3) {
                System.out.println("\n--- Comparison (Expected: 101000) ---");
                run(false);
                run(true);
            } else if (c != 4) {
                System.out.println("Invalid choice!");
            }
        }

        s.close();
    }
}