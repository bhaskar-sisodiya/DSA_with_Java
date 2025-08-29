public class IsSorted {
    static boolean isSorted(int arr[], int index) {
        if (arr.length <= 1) return true;
        if (index == arr.length-1) {
            return true;
        }
        if (arr[index] > arr[index+1]) return false;
        return isSorted(arr, index+1);
    }
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        System.out.println("The given array is " + (isSorted(arr, 0)?"":"not ") + "sorted.");
    }
}
