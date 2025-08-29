import java.util.Scanner;

public class IsPrime {
    static void isPrime(int num, int i) {
        if (num == 2 || i > num/2) {
            System.out.println(num + " is a prime number.");
            return;
        }
        if (num < 2 || num%i == 0) {
            System.out.println(num + " is not a prime number.");
            return;
        }
        isPrime(num, i+1);
    }

    static boolean checkPrime(int num, int i) {
        if (num == 2 || i > num/2) {
            return true;
        }
        if (num < 2 || num%i == 0) {
            return false;
        }
        return checkPrime(num, i+1);
    }

    static int prime(int num) {
        if (num < 2) {
            return 0;
        }
        if (checkPrime(num, 2)) {
            return prime(num-1) + 1;
        }
        else {
            return prime(num-1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        isPrime(num, 2);
        int countPrimes = prime(num);
        System.out.println("Prime numbers from 2 to " + num + ": " + countPrimes);
        scanner.close();
    }
}
