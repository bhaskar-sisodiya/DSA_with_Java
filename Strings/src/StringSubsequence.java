public class StringSubsequence {
    static void subSeq(String str, String result) {
        if (str.length() == 0) {
            System.out.println(result);
            return;
        }
        String ch= String.valueOf(str.charAt(0));
        str = str.substring(1);
        // not pick
        subSeq(str, result);
        // pick
        subSeq(str, result+ch);
    }

    public static void main(String[] args) {
        subSeq("amit", "");
    }
}
