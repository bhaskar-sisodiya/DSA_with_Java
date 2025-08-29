public class LinearSearch {
    static int search(int arr[], int index, int val) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == val) {
            return index;
        }
        return search(arr, index+1, val);
    }

    static int occurences(int arr[], int index, int val) {
        if (index == arr.length) {
            return 0;
        }
        if (arr[index] == val) {
            return occurences(arr, index+1, val)+1;
        }
        return occurences(arr, index+1, val);
    }

    // static int[] searchOccur(int arr[], int index, int val) {
    //     if (index == arr.length) {
    //         return new int[occurences(arr, index-(arr.length), val)];
    //     }
    //     int numIdx[] = searchOccur(arr, index+1, val);
    //     if (arr[index] == val) {
    //         int count = occurences(arr, 0, val) - occurences(arr, index, val);
    //         numIdx[count] = index;
    //     }
    //     return numIdx;
    // }

    static int[] helper(int arr[], int index, int val, int count) {
        // base case
        if (arr.length == index) {
            int result[] = new int[count];
            return result;
        }
        if (arr[index] == val) {
            count++;
        }
        int result[] = helper(arr, index+1, val, count);
        // backtrack
        if (arr[index] == val) {
            result[count - 1] = index;
        }
        return result;
    }

    static int[] searchOccur(int arr[], int index, int val) {
        return helper(arr, index, val, 0);
    }

    public static void main(String[] args) {
        int arr[] = {90, 10, 30, 88, 55, 88, 100, 88, 77};
        int value = 88;
        // int index = search(arr, 0, value);
        // System.out.println(index >= 0? "Found at index: " + index : "Not found.");
        // System.out.println("Number of occurences: " + occurences(arr, 0, value));
        int ans[] = searchOccur(arr, 0, value);
        for (int i=0; i<ans.length; i++) {
            System.out.println("index: "+ ans[i]);
        }
    }
}
