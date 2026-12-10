import java.util.*;

class Item {
    int id, qty;
    String name;
    double price;

    Item(int id, String name, int qty, double price) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }

    public String toString() {
        return id + " " + name + " " + qty + " " + price;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Item> l = new ArrayList<>();
        int c = 1;

        while (c != 0) {
            System.out.println("1 Add 2 Update 3 Delete 4 SortPrice 5 SortQty 6 Search 7 Show 0 Exit");
            c = s.nextInt();

            if (c == 1) {
                System.out.println("Enter id name qty price:");
                int id = s.nextInt();
                String name = s.next();
                int qty = s.nextInt();
                double price = s.nextDouble();

                boolean exists = false;
                for (Item item : l) {
                    if (item.id == id) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("Item ID already exists!");
                } else if (qty < 0 || price < 0 || !Double.isFinite(price)) {
                    System.out.println("Quantity and price must be valid and non-negative.");
                } else {
                    l.add(new Item(id, name, qty, price));
                }
            } else if (c == 2) {
                System.out.println("Enter id and new qty:");
                int id = s.nextInt();
                int qty = s.nextInt();
                boolean found = false;

                if (qty < 0) {
                    System.out.println("Quantity cannot be negative.");
                } else {
                    for (Item i : l) {
                        if (i.id == id) {
                            i.qty = qty;
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Item not found!");
                    }
                }
            } else if (c == 3) {
                System.out.println("Enter id:");
                int id = s.nextInt();
                boolean found = false;

                for (int i = 0; i < l.size(); i++) {
                    if (l.get(i).id == id) {
                        l.remove(i);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Item not found!");
                }
            } else if (c == 4) {
                l.sort(Comparator.comparingDouble(i -> i.price));
                System.out.println(l);
            } else if (c == 5) {
                l.sort(Comparator.comparingInt(i -> i.qty));
                System.out.println(l);
            } else if (c == 6) {
                System.out.println("Enter name:");
                String name = s.next();
                boolean found = false;

                for (Item i : l) {
                    if (i.name.equalsIgnoreCase(name)) {
                        System.out.println(i);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Item not found!");
                }
            } else if (c == 7) {
                System.out.println(l);
            } else if (c != 0) {
                System.out.println("Invalid choice!");
            }
        }

        s.close();
    }
}
