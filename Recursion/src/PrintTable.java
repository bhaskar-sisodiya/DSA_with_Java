import java.util.Scanner;

public class PrintTable {

    static void print(int num, int i) {
        if (i == 0) {
            return;
        }
        print(num, i-1);
        System.out.println(num + " * " + i + " = " + num*i);
    }

    static String printTable2(int num, int i) {
        if (i == 10) {
            return num+ " * " + i + " = " + num*i;
        }

        String table = printTable2(num, i+1);
        String curr = num + " * " + i + " = " + num*i+"\n";
        return curr+table;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        print(5, 10);
        String table = printTable2(5, 1);
        System.out.println();
        System.out.println(table);
        scanner.close();
    }
}
