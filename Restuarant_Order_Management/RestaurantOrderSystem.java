package RestaurantOrderManagement;

import java.util.Scanner;

public class RestaurantOrderSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LinkedQueue orders = new LinkedQueue();

        int orderId = 101;
        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("   RESTAURANT ORDER MANAGEMENT");
            System.out.println("====================================");
            System.out.println("1. Place New Order");
            System.out.println("2. Process First Order");
            System.out.println("3. Display First Order");
            System.out.println("4. Display Last Order");
            System.out.println("5. Display All Pending Orders");
            System.out.println("6. Count Pending Orders");
            System.out.println("7. Search Order by ID");
            System.out.println("8. Remaining Orders");
            System.out.println("9. Clear All Orders");
            System.out.println("10. Exit");
            System.out.println("====================================");

            System.out.print("Enter your choice: ");

            choice = readNumber(input);

            if (choice == 1) {

                // Place New Order

                System.out.println("\n--- PLACE NEW ORDER ---");

                System.out.print("Enter Customer Name: ");
                String name = input.nextLine();

                while (name.trim().isEmpty()) {

                    System.out.print("Name cannot be empty. Enter again: ");
                    name = input.nextLine();
                }

                System.out.print("Enter Food Name: ");
                String food = input.nextLine();

                while (food.trim().isEmpty()) {

                    System.out.print("Food name cannot be empty. Enter again: ");
                    food = input.nextLine();
                }

                System.out.print("Enter Quantity: ");
                int quantity = readNumber(input);

                while (quantity <= 0) {

                    System.out.print("Quantity must be greater than zero: ");
                    quantity = readNumber(input);
                }

                Order newOrder = new Order(
                        orderId, name, food, quantity
                );

                orders.enqueue(newOrder);

                System.out.println("\nOrder added successfully!");
                System.out.println("Your Order ID: " + orderId);

                orderId++;

            }

            else if (choice == 2) {

                // Process First Order

                System.out.println("\n--- PROCESS FIRST ORDER ---");

                if (orders.isEmpty()) {

                    System.out.println("No pending orders to process!");

                } else {

                    Order processedOrder = orders.dequeue();

                    System.out.println("Order processed successfully!");

                    processedOrder.displayOrder();
                }

            }

            else if (choice == 3) {

                // Display First Order

                System.out.println("\n--- FIRST ORDER ---");

                if (orders.isEmpty()) {

                    System.out.println("No pending orders!");

                } else {

                    orders.peek().displayOrder();
                }

            }

            else if (choice == 4) {

                // Display Last Order

                System.out.println("\n--- LAST ORDER ---");

                if (orders.isEmpty()) {

                    System.out.println("No pending orders!");

                } else {

                    orders.getLast().displayOrder();
                }

            }

            else if (choice == 5) {

                // Display All Pending Orders

                System.out.println("\n--- ALL PENDING ORDERS ---");

                orders.displayAll();

            }

            else if (choice == 6) {

                // Count Pending Orders

                System.out.println("\n--- PENDING ORDER COUNT ---");

                System.out.println(
                        "Total Pending Orders: " + orders.size()
                );

            }

            else if (choice == 7) {

                // Search Order by ID

                System.out.println("\n--- SEARCH ORDER ---");

                System.out.print("Enter Order ID: ");

                int searchId = readNumber(input);

                Order foundOrder = orders.searchOrder(searchId);

                if (foundOrder == null) {

                    System.out.println("Order not found!");

                } else {

                    System.out.println("Order found successfully!");

                    foundOrder.displayOrder();
                }

            }

            else if (choice == 8) {

                // Display Remaining Orders

                System.out.println("\n--- REMAINING ORDERS ---");

                orders.displayRemainingOrders();

            }

            else if (choice == 9) {

                // Clear All Orders

                System.out.println("\n--- CLEAR ALL ORDERS ---");

                if (orders.isEmpty()) {

                    System.out.println("Queue is already empty!");

                } else {

                    orders.clearAll();

                }

            }

            else if (choice == 10) {

                // Exit

                System.out.println("\nThank you for using our system!");
                System.out.println("Goodbye!");

            }

            else {

                System.out.println("Invalid choice! Please select 1-10.");

            }

        } while (choice != 10);

        input.close();
    }

    // Method to read valid integer input

    public static int readNumber(Scanner input) {

        while (true) {

            String value = input.nextLine();

            try {

                return Integer.parseInt(value);

            } catch (NumberFormatException e) {

                System.out.print("Please enter a valid number: ");

            }
        }
    }
}