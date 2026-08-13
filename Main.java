import java.util.Scanner;

class FoodOrder {

    void order(String item) {
        System.out.println("Ordered 1 item: " + item);
    }

    void order(String item1, String item2) {
        System.out.println("Ordered 2 items: " + item1 + " and " + item2);
    }

    void order(String item, int quantity) {
        System.out.println("Ordered " + quantity + " x " + item);
    }

    void prepareFood() {
        System.out.println("Preparing food...");
    }

    void bill(int amount) {
        System.out.println("Total Bill: Rs." + amount);
    }
}

class Dominos extends FoodOrder {

    @Override
    void prepareFood() {
        System.out.println("Preparing Pizza at Dominos...");
    }

    @Override
    void bill(int amount) {
        amount += 40;
        System.out.println("Dominos Bill: Rs." + amount);
    }
}

class McDonalds extends FoodOrder {

    @Override
    void prepareFood() {
        System.out.println("Preparing Burger and Fries at McDonalds...");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to Food App ===");
        System.out.println("1. Dominos");
        System.out.println("2. McDonalds");
        System.out.print("Choose restaurant: ");

        int choice = sc.nextInt();
        sc.nextLine();

        FoodOrder order;

        if (choice == 1) {
            order = new Dominos();
        } else if (choice == 2) {
            order = new McDonalds();
        } else {
            System.out.println("Invalid restaurant choice.");
            sc.close();
            return;
        }

        order.prepareFood();

        System.out.print("Enter item name: ");
        String item = sc.nextLine();

        System.out.println("\n1. Single item");
        System.out.println("2. Two items");
        System.out.println("3. Item with quantity");
        System.out.print("Choose option: ");

        int option = sc.nextInt();

        if (option == 1) {

            order.order(item);
            order.bill(200);

        } else if (option == 2) {

            sc.nextLine();
            System.out.print("Enter second item: ");
            String item2 = sc.nextLine();

            order.order(item, item2);
            order.bill(350);

        } else if (option == 3) {

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            order.order(item, quantity);
            order.bill(200 * quantity);

        } else {

            System.out.println("Invalid order option.");
        }

        sc.close();
    }
}