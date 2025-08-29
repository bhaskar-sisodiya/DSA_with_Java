import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the id: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // eat
        System.out.print("Enter the Name: ");
        String name = scanner.nextLine();
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        scanner.close();
    }
}
