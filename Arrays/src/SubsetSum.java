public class SubsetSum {
    static int countSubset(int[] arr, int index, int target) {
        if (target == 0) {
            return 1;
        }
        if (target < 0) {
            return 0;
        }
        if (index == arr.length) return 0;
        return countSubset(arr, index+1, target-arr[index]) + countSubset(arr, index+1, target);
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        System.out.println("No. of ways: " + countSubset(arr, 0, 6));
    }
}
