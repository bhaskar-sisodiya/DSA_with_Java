public class Max {
    static int max(int arr[], int index) {
        if (index == arr.length) {
            return Integer.MIN_VALUE;
        }
        int maxNum = max(arr, index+1);
        return arr[index]>maxNum? arr[index] : maxNum;
    }
    public static void main(String[] args) {
        int arr[] = {90, 100, 8, 50, 88, 66};
        int r = max(arr, 0);
        System.out.println("Max is " + r);
    }
}
