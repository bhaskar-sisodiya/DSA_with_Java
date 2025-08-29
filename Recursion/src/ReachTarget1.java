public class ReachTarget1 {
    static int noOfWays(int tar) {
        int ways = 0;
        if (tar == 0) {
            return 1;
        }
        if (tar < 0) {
            return 0;
        }
        for (int i=1; i<=6; i++) {
            if (tar-i >= 0) {
                ways += noOfWays(tar-i);
            }
            else break;
        }
        return ways;
    }
    static void printPos(int start, int end, String result) {
        if (start == end) {
            System.out.println(result+",");
        }
        if (start > end) {
            return;
        }
        for (int dice = 1; dice <= 6; dice++) {
            printPos(start+dice, end, result + dice);
        }
    }
    public static void main(String[] args) {
        printPos(0, 10, "");
        System.out.println(noOfWays(10));
    }
}
