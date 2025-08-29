import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Date;

public class Wrapper {
    public static void main(String[] args) {
        int x = 10; // 4 bytes
        byte y = (byte) x;
        int z = y;
        Integer h = 1000;
        byte g = h.byteValue();  // h.xxxValue();
        String g1 = "1000";
        int b2 = Integer.parseInt(g1);
        System.out.println(z);
        System.out.println(g);
        System.out.println(b2);
        System.out.println(Integer.toHexString(45));
        System.out.println(Integer.toOctalString(55));
        System.out.println(Integer.toBinaryString(22));

        String name = "Bhaskar"; // char[]
        System.out.println(name);
        String name1 = new String("Bhaskar");
        System.out.println(name1);

        String a = "Amit";
        String b = "Amit";
        String c = new String("Amit").intern();
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(c));
        System.out.println(a.equalsIgnoreCase(c));
        System.out.println(a.compareTo(b));
        b = "Bhaskar";
        System.out.println(a == b);


        StringBuffer sb = new StringBuffer();
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        sb.append("hi");
        sb.append("adsfsflfslafdfldfsjdfjksfdjsdfsgl");
        System.out.println(sb.capacity());
        System.out.println(sb);

        System.out.println(new Date());
        Date date = new Date();
        DateFormat df = DateFormat.getDateInstance();
        System.out.println(df.format(date));
        double price = 993454.34;
        NumberFormat n = NumberFormat.getCurrencyInstance();
        System.out.println(n.format(price));
        BigInteger bigNum1 = new BigInteger("540469567350464769246");
        BigInteger bigNum2 = new BigInteger("540469567350464769246");
        BigInteger bigNum3 = bigNum1.add(bigNum2);
        System.out.println(bigNum3);

        BigDecimal bb = new BigDecimal("537043745.4309574");
        BigDecimal bb2 = new BigDecimal(7435905.46);
        System.out.println(bb);
        System.out.println(bb2);
    }
}
