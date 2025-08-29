import java.util.Scanner;

public class Pattern {
    static void pattern1(int rows) {
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern2(int rows) {
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= rows-row+1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    static void pattern3(int rows) {
        for (int row=1; row<=rows; row++) {
            // for (int col=1; col<=rows; col++) {
            //     if (col <= rows-row) {
            //         System.out.print(" ");
            //     }
            //     else {
            //         System.out.print("*");
            //     }
            // }
            System.out.print(" ".repeat(rows-row));
            System.out.print("*".repeat(row));
            System.out.println();
        }
    }

    static void pattern4(int rows) {
        for (int row=1; row<=rows; row++) {
            System.out.print("*".repeat(rows-row+1));
            System.out.println();
        }
    }

    static void pattern5(int rows) {
        System.out.println("*".repeat(rows));
        for (int row=2; row<rows; row++) {
            System.out.print("*");
            System.out.print(" ".repeat(rows-2));
            System.out.println("*");
        }
        System.out.println("*".repeat(rows));
    }

    static void pattern6(int rows) {
        for (int row=1; row<=rows; row++) {
            System.out.print(" ".repeat(rows-row));
            System.out.println("* ".repeat(row));
        }
    }

    static void pattern7(int rows) {
        for (int row=1; row<=rows; row++) {
            System.out.print(" ".repeat(row));
            System.out.println("* ".repeat(rows-row+1));
        }
    }

    static void pattern8(int rows) {
        for (int row=1; row<=rows; row++) {
            System.out.print(" ".repeat(rows-row));
            System.out.println("*".repeat(1+(2*(row-1))));
        }
    }
    
    static void pattern9(int rows) {
        for (int row=1; row<=rows; row++) {
            System.out.print(" ".repeat(row));
            System.out.println("*".repeat(2*(rows-row)+1));
        }
    }

    static void pattern10(int rows) {
        pattern6(rows);
        pattern7(rows-1);
    }

    static void pattern11(int rows) {
        pattern8(rows);
        pattern9(rows-1);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        pattern1(rows);
        System.out.println();
        pattern2(rows);
        System.out.println();
        pattern3(rows);
        System.out.println();
        pattern4(rows);
        System.out.println();
        pattern5(rows);
        System.out.println();
        pattern6(rows);
        System.out.println();
        pattern7(rows);
        System.out.println();
        pattern8(rows);
        System.out.println();
        pattern9(rows);
        System.out.println();
        pattern10(rows);
        System.out.println();
        pattern11(rows);
        scanner.close();
    }
}
