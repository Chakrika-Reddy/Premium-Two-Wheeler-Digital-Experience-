import java.util.*;

/**
 * CO2: ADT for Bike using Object-Oriented principles.
 */
class Bike {
    String id;
    String model;
    double price;

    public Bike(String id, String model, double price) {
        this.id = id;
        this.model = model;
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Model: " + model + " | Price: ₹" + price;
    }
}

/**
 * CO2: Implementation of a Singly Linked List for Inventory.
 * CO1: Includes Sorting (Bubble Sort) and Searching (Linear Search).
 */
class BikeInventory {
    private class Node {
        Bike data;
        Node next;
        Node(Bike bike) { this.data = bike; this.next = null; }
    }

    private Node head = null;

    public void insert(Bike bike) {
        Node newNode = new Node(bike);
        if (head == null) head = newNode;
        else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    // CO1: Linear Search - Complexity O(n)
    public Bike linearSearch(String modelName) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.model.equalsIgnoreCase(modelName)) return temp.data;
            temp = temp.next;
        }
        return null;
    }

    // CO1: Bubble Sort by Price - Complexity O(n^2)
    public void sortByPrice() {
        if (head == null || head.next == null) return;
        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {
                if (current.data.price > current.next.data.price) {
                    Bike temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

/**
 * Main Application demonstrating CO3, CO4, and CO5.
 */
public class BikeZoneApp {
    public static void main(String[] args) {
        // --- CO4: Java Collections & Hashing ---
        // Using HashMap for O(1) average lookup for Bike IDs
        Map<String, Bike> quickLookup = new HashMap<>();
        
        // --- CO2: Linked List Inventory ---
        BikeInventory inventory = new BikeInventory();

        // Seed Data
        Bike b1 = new Bike("B001", "Royal Enfield Classic 350", 193000);
        Bike b2 = new Bike("B002", "Yamaha R15 V4", 182000);
        Bike b3 = new Bike("B003", "KTM Duke 390", 311000);

        inventory.insert(b1);
        inventory.insert(b2);
        inventory.insert(b3);
        quickLookup.put(b1.id, b1);
        quickLookup.put(b2.id, b2);
        quickLookup.put(b3.id, b3);

        // --- CO3: Queues for Real-World Workflow ---
        // Modeling a customer service queue (First-Come, First-Served)
        Queue<String> testRideQueue = new LinkedList<>();
        testRideQueue.add("Customer: John (Requesting R15 Test Ride)");
        testRideQueue.add("Customer: Sarah (Requesting KTM Test Ride)");

        // --- Output Section ---
        System.out.println("=== BikeZone Inventory (Unsorted) ===");
        inventory.display();

        System.out.println("\n=== CO1: Sorting Inventory by Price (Bubble Sort) ===");
        inventory.sortByPrice();
        inventory.display();

        System.out.println("\n=== CO1: Linear Search Result ===");
        Bike found = inventory.linearSearch("Yamaha R15 V4");
        System.out.println(found != null ? "Found: " + found : "Not Found");

        System.out.println("\n=== CO4: Hash-Based Fast ID Lookup (O(1)) ===");
        System.out.println("ID B003: " + quickLookup.get("B003"));

        System.out.println("\n=== CO3: Processing Customer Service Workflow ===");
        while (!testRideQueue.isEmpty()) {
            System.out.println("Processing " + testRideQueue.poll());
        }
    }
}