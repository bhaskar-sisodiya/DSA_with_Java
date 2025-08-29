import java.util.Scanner;

public class VowelFreq {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = scanner.nextLine();
        int hash[] = new int[5];
        int n = str.length();
        for (int i=0; i<n; i++) {
            char ch = Character.toLowerCase(str.charAt(i));
            if (ch == 'a') hash[0]++;
            else if (ch == 'e') hash[1]++;
            else if (ch == 'i') hash[2]++;
            else if (ch == 'o') hash[3]++;
            else if (ch == 'u') hash[4]++;
        }
        System.out.println("a: " + hash[0]);
        System.out.println("e: " + hash[1]);
        System.out.println("i: " + hash[2]);
        System.out.println("o: " + hash[3]);
        System.out.println("u: " + hash[4]);
        scanner.close();
    }
}
