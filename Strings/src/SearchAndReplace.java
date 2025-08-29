public class SearchAndReplace {
    static String searchAndReplace(String str, char search, char replace) {
        if (str.length() == 0) {
            return "";
        }
        char ch = str.charAt(0);
        String sub = str.substring(1);
        if (ch == search) ch = replace;
        return String.valueOf(ch)+searchAndReplace(sub, search, replace);
    }
    public static void main(String[] args) {
        String r = searchAndReplace("Hello", 'l', 'x');
        System.out.println(r);
    }
}
