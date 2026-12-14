package RestaurantOrderManagement;


class Node {

        Order data;
        Node next;

        public Node(Order data) {
            this.data = data;
            this.next = null;
        }
    }

    public class LinkedQueue {

        private Node front;
        private Node rear;
        private int count;

        public LinkedQueue() {
            front = null;
            rear = null;
            count = 0;
        }

        // Add order at the rear
        public void enqueue(Order order) {

            Node newNode = new Node(order);

            if (front == null) {
                front = newNode;
                rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }

            count++;
        }

        // Remove first order
        public Order dequeue() {

            if (front == null) {
                return null;
            }

            Order order = front.data;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            count--;

            return order;
        }

        // Display first order
        public Order peek() {

            if (front == null) {
                return null;
            }

            return front.data;
        }

        // Display last order
        public Order getLast() {

            if (rear == null) {
                return null;
            }

            return rear.data;
        }

        // Search order using traversal
        public Order searchOrder(int id) {

            Node current = front;

            while (current != null) {

                if (current.data.getOrderId() == id) {
                    return current.data;
                }

                current = current.next;
            }

            return null;
        }

        // Check if queue is empty
        public boolean isEmpty() {
            return front == null;
        }

        // Count pending orders
        public int size() {
            return count;
        }

        // Display all orders
        public void displayAll() {

            if (isEmpty()) {
                System.out.println("No pending orders!");
                return;
            }

            Node current = front;

            while (current != null) {

                current.data.displayOrder();

                current = current.next;
            }
        }

        // Display remaining orders
        public void displayRemainingOrders() {

            if (isEmpty()) {
                System.out.println("No remaining orders!");
                return;
            }

            Node current = front;

            System.out.println("--- REMAINING ORDERS ---");

            while (current != null) {

                current.data.displayOrder();

                current = current.next;
            }
        }

        // Clear all pending orders
        public void clearAll() {

            front = null;
            rear = null;
            count = 0;

            System.out.println("All orders cleared successfully!");
        }
    }
