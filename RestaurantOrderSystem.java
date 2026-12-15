package CH5;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RestaurantOrderSystem {
    static Scanner input = new Scanner(System.in);

     static Queue<Order> orders = new LinkedList<>();

    // Order class
    static class Order {
        int id;
        String customer;
        String food;
        double price;

        Order(int id, String customer, String food, double price) {
            this.id = id;
            this.customer = customer;
            this.food = food;
            this.price = price;
        }

        public String toString() {
            return "Order ID: " + id +
                    "\nCustomer: " + customer +
                    "\nFood: " + food +
                    "\nPrice: $" + price;
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n------RESTAURANT ORDER MANAGEMENT SYSTEM ------");
            System.out.println("1. Add Order");
            System.out.println("2. Search Order");
            System.out.println("3. Display All Orders");
            System.out.println("4. Display First Order");
            System.out.println("5. Display Last Order");
            System.out.println("6. Process First Order");
            System.out.println("7. Count Pending Orders");
            System.out.println("8. Remaining Orders");
            System.out.println("9. Clear All Orders");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addOrder();
                    break;

                case 2:
                    searchOrder();
                    break;

                case 3:
                    displayOrders();
                    break;

                case 4:
                    displayFirstOrder();
                    break;

                case 5:
                    displayLastOrder();
                    break;

                case 6:
                    processOrder();
                    break;

                case 7:
                    countOrders();
                    break;

                case 8:
                    remainingOrders();
                    break;

                case 9:
                    clearOrders();
                    break;

                case 10:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);
    }

    // Add Order
    static void addOrder() {

        System.out.print("Enter Order ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (Order order : orders) {
            if (order.id == id) {
                System.out.println("Order ID already exists.");
                return;
            }
        }

        System.out.print("Enter Customer Name: ");
        String customer = input.nextLine();

        System.out.print("Enter Food Name: ");
        String food = input.nextLine();

        System.out.print("Enter Price: ");
        double price = input.nextDouble();
        input.nextLine();

        if (price < 0) {
            System.out.println("Price cannot be negative.");
            return;
        }

        Order newOrder = new Order(id, customer, food, price);

        orders.offer(newOrder);

        System.out.println("Order added successfully!");
    }

    // Search Order
    static void searchOrder() {

        System.out.print("Enter Order ID: ");
        int id = input.nextInt();

        for (Order order : orders) {

            if (order.id == id) {
                System.out.println("Order Found!");
                System.out.println(order);
                return;
            }
        }

        System.out.println("Order not found.");
    }

    // Display All Orders
    static void displayOrders() {

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        for (Order order : orders) {
            System.out.println("--------------------");
            System.out.println(order);
        }
    }

    // Display First Order
    static void displayFirstOrder() {

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        System.out.println("First Order:");
        System.out.println(orders.peek());
    }

    // Display Last Order
    static void displayLastOrder() {

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        LinkedList<Order> list = (LinkedList<Order>) orders;

        System.out.println("Last Order:");
        System.out.println(list.getLast());
    }

    // Process First Order
    static void processOrder() {

        if (orders.isEmpty()) {
            System.out.println("No orders to process.");
            return;
        }

        Order order = orders.poll();

        System.out.println("Processed Order:");
        System.out.println(order);

        System.out.println("Order processed successfully!");
    }

    // Count Orders
    static void countOrders() {

        System.out.println("Pending Orders: " + orders.size());
    }

    // Remaining Orders
    static void remainingOrders() {

        System.out.println("Remaining Orders: " + orders.size());

        displayOrders();
    }

    // Clear All Orders
    static void clearOrders() {

        orders.clear();

        System.out.println("All orders cleared successfully.");
    }
}

