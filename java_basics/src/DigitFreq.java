import java.util.Scanner;

public class DigitFreq {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int freq[] = new int[10];
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int temp = num;
        while (temp != 0) {
            int digit = temp % 10;
            freq[digit]++;
            temp /= 10;
        }
        System.out.println("Frequencies of Digits:");
        for (int i=0; i<10; i++) {
            System.out.println("Number of " + i + " in " + num + " = " + freq[i]);
        }
        scanner.close();
    }
}



