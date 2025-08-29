import java.util.Scanner;

public class ProperCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a name: ");
        String name = scanner.nextLine();
        String arr[] = name.split(" ");
        for (String str : arr) {
            System.out.println(str);
        }
        scanner.close();
    }
}
