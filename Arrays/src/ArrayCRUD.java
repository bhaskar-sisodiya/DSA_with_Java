import java.util.Scanner;

class ArrayOperations {
    // Instance Members
    int arr[];
    int size;
    int capacity;   // added from my side

    // Constructor
    ArrayOperations(int capacity) {
        arr = new int[capacity];
        size = 0;
        this.capacity = capacity;
    }

    void insert(int index, int value) {
        if (index < 0 || index > size) {
            System.out.println("Index out of bounds. Insertion failed!!!");
            return;
        }
        if (size == capacity) {
            System.out.println("Array is completely filled. Insertion failed!!!");
            return;
        }
        if (index < size) {
            for (int i=size-1; i>=index; i--) {
                arr[i+1] = arr[i]; 
            }
        }
        arr[index] = value;
        size++;
        System.out.println("Insertion successful...");
    }

    void remove(int value) {
        int idx = search(value);
        if (idx == -1) {
            System.out.println(value + " not present.");
            return;
        }
        
        for (int i=idx; i<size-1; i++) {
            arr[i] = arr[i+1];
        }
        size--;
        System.out.println("Deletion successful...");
    }

    int search(int value) {
        for (int i=0; i<size; i++) {
            if (arr[i] == value) return i;
        }
        return -1;
    }

    boolean update(int oldValue, int newValue) {
        int idx = search(oldValue);
        if (idx == -1) {
            System.out.println(oldValue + " not found.");
            return false;
        }
        arr[idx] = newValue;
        return true;
    }

    void print() {
        for (int i=0; i<size; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    int max() {
        int maximum = Integer.MIN_VALUE;
        for (int i=0; i<size; i++) {
            if (arr[i] > maximum) maximum = arr[i];
        }
        return maximum;
    }
}

public class ArrayCRUD {
    public static void main(String[] args) {
        ArrayOperations opr = new ArrayOperations(10);
        Scanner scanner = new Scanner(System.in);
        loop: while (true) {
            System.out.println("1. Add");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Update");
            System.out.println("5. Print");
            System.out.println("6. Max");
            System.out.println("7. Exit");
            System.out.print("Enter the Choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    // opr.insert(8, 100); // Error
                    opr.insert(0, 100); // insert
                    opr.insert(0, 200);
                    opr.insert(1, 8888);
                    break;
                case 2:
                    opr.remove(1000);// not found
                    opr.remove(100); // remove it
                    break;
                case 3:
                    int index = opr.search(200);
                    System.out.println(index >= 0 ? "Found" : "Not Found");
                    break;
                case 4:
                    boolean result = opr.update(200, 2000);
                    System.out.println(result ? "Updated" : "Not Updated");
                    break;
                case 5:
                    opr.print();
                    break;
                case 6:
                    int maxNum = opr.max();
                    System.out.println("Maximum element: " + maxNum);
                    break;
                case 7:
                    break loop;
                default:
                    System.out.println("Wrong Choice....");
            }
            System.out.println();
            System.out.println();
        }
        scanner.close();
    }
}
