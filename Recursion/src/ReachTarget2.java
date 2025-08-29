public class ReachTarget2 {
    static int noOfWays(int row, int col) {
        if (row == 0 && col == 0) {
            return 1;
        }
        if (row < 0 || col < 0) {
            return 0;
        }
        return noOfWays(row - 1, col) + noOfWays(row, col - 1);
    }

    static void printNoOfWays(int tarI, int tarJ, String res) {
        if (tarI == 0 && tarJ == 0) {
            System.out.println(res);
            return;
        }
        if (tarI < 0 || tarJ < 0)
            return;
        printNoOfWays(tarI - 1, tarJ, "D" + res);
        printNoOfWays(tarI, tarJ - 1, "R" + res);
    }

    public static void main(String[] args) {
        printNoOfWays(2, 2, "");
        System.out.println(noOfWays(2, 2));
    }
}
