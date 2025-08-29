public class ArrayBasics {
    public static void main(String[] args) {
        int p[][] = new int [3][4];
        int []p2[] = new int[3][4];
        int [][] p3 = new int [3][4];
        int [][] p4 = {{1,2,3},{4,5,6},{7,8,9}};
        // zig-zag array
        int [][] p5 = new int[3][];
        p5[0] = new int[10];
        p5[1] = new int[20];
        p5[2] = new int[30];

        int a[] = {10,20,30};
        int [] b = {10,20,30};
        int c[] = new int[10];
        int []d = new int[10];
        int []e = new int[]{10,20,30};

        for (int i=0; i<a.length; i++) {
            System.out.println(a[i]);
        }

        for (int i=0; i<p5.length; i++) {
            for (int j=0; j<p5[i].length; j++) {
                System.out.print(p5[i][j]);
            }
            System.out.println();
        }
    }
}
