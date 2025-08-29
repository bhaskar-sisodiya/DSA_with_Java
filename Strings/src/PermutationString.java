import java.util.HashSet;
import java.util.Set;

public class PermutationString {
        // static void helper(String[] letters,int index, String res, Set<String> set) {
        //     if (res.length() == letters.length) {
        //         if (!set.contains(res)) {
        //             System.out.println(res);
        //             set.add(res);
        //         }
        //         return;
        //     }
        //     int n = letters.length;
        //     for (int i=0; i<n; i++) {
        //         String ch = letters[i];
        //         letters[i] = "0";
        //         if (ch != "0") helper(letters, i, res+ch, set);
        //         letters[i] = ch;
        //     }
        // }
        // static void permutation(String str) {
        //     Set<String> set = new HashSet<>();
        //     helper(str.split(""), 0, "", set);
        // }

        static void permutation(String str) {
            
        }
    public static void main(String[] args) {
        permutation("tea");
    }
}
