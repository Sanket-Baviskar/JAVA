import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;

class Auction {
    static ConcurrentSkipListMap<Integer, CopyOnWriteArrayList<String>> b =
        new ConcurrentSkipListMap<>();

    public static void main(String[] args) throws InterruptedException {
        Scanner s = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
        int c = 0;

        while (c != 4) {
            System.out.println("\n1. Run Auction  2. View Log  3. Winning Bid  4. Exit");
            System.out.print("Enter choice: ");

            if (!s.hasNextInt()) {
                System.out.println("Invalid input! Enter a number (1-4).");
                s.next();
                continue;
            }
            c = s.nextInt();

            if (c == 1) {
                b.clear();
                ExecutorService ex = Executors.newFixedThreadPool(3);

                for (int i = 1; i <= 5; i++) {
                    int n = i;
                    ex.submit(() -> {
                        int a = ThreadLocalRandom.current().nextInt(100, 1000);
                        String timestamp = LocalTime.now().format(fmt);
                        String log = "Bidder" + n + " @ " + timestamp;

                        b.computeIfAbsent(a, k -> new CopyOnWriteArrayList<>()).add(log);
                        System.out.println("Bidder" + n + " bids " + a + " [" + timestamp + "]");
                    });
                }

                ex.shutdown();
                if (!ex.awaitTermination(5, TimeUnit.SECONDS)) {
                    ex.shutdownNow();
                }
            } else if (c == 2) {
                if (b.isEmpty()) {
                    System.out.println("No bids yet!");
                } else {
                    System.out.println("\n--- Bid Log (Sorted Low to High) ---");
                    for (Map.Entry<Integer, CopyOnWriteArrayList<String>> entry : b.entrySet()) {
                        for (String log : entry.getValue()) {
                            System.out.println("Bid: " + entry.getKey() + " | " + log);
                        }
                    }
                }
            } else if (c == 3) {
                Map.Entry<Integer, CopyOnWriteArrayList<String>> top = b.lastEntry();
                if (top == null) {
                    System.out.println("No bids yet!");
                } else {
                    System.out.println("Winning Bid: " + top.getKey());
                    System.out.println("Winner(s)  : " + top.getValue());
                }
            } else if (c != 4) {
                System.out.println("Invalid choice!");
            }
        }

        s.close();
    }
}