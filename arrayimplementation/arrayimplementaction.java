
import java.util.Scanner;
import java.util.Arrays;

class DynamicArray {

    private final int initialCapacity = 16;
    private int arr[];
    private int size;
    private int capacity;

    // Constructor
    DynamicArray() {
        size = 0;
        arr = new int[initialCapacity];
        capacity = initialCapacity;
    }

    // Insert at end
    public void add(int val) {
        if (size == capacity) {
            expandArray();
        }

        arr[size] = val;
        size++;
    }

    // Expand array
    private void expandArray() {
        capacity = capacity * 2;
        arr = Arrays.copyOf(arr, capacity);
    }

    // Display array
    public void display() {
        if (size == 0) {
            System.out.println("Array is empty");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Insert at specific position
    public void insertAtpos(int pos, int val) {

        if (pos < 0 || pos > size) {
            System.out.println("Invalid position");
            return;
        }

        if (size == capacity) {
            expandArray();
        }

        for (int i = size; i > pos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[pos] = val;
        size++;

        System.out.println("Element inserted successfully");
    }

    // Delete at specific position
    public void deleteAtpos(int pos) {

        if (pos < 0 || pos >= size) {
            System.out.println("Invalid position");
            return;
        }

        for (int i = pos; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        size--;

        System.out.println("Element deleted successfully");
    }
}

// Main class
class arrayimplementaction {

    public static void main(String[] args) {

        int val;
        int pos;

        Scanner sc = new Scanner(System.in);

        DynamicArray list = new DynamicArray();

        while (true) {

            System.out.println("\n1. Insert at end");
            System.out.println("2. Display the list");
            System.out.println("3. Insert at specified position");
            System.out.println("4. Delete from specified position");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter the data: ");
                    val = sc.nextInt();

                    list.add(val);
                    break;

                case 2:
                    list.display();
                    break;

                case 3:
                    System.out.print("Enter the position (starts at 0): ");
                    pos = sc.nextInt();

                    System.out.print("Enter the data: ");
                    val = sc.nextInt();

                    list.insertAtpos(pos, val);
                    break;

                case 4:
                    System.out.print("Enter the position (starts at 0): ");
                    pos = sc.nextInt();

                    list.deleteAtpos(pos);
                    break;

                case 5:
                    System.out.println("Program exited");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}