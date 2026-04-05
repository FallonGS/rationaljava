import java.math.BigInteger;
import java.util.Scanner;

public class RationalTest {
    public static Rational parse(String s) {
        s = s.trim();
        String[] parts = s.split("/");
        BigInteger n = new BigInteger(parts[0].trim());
        BigInteger d = parts.length > 1 ? new BigInteger(parts[1].trim()) : BigInteger.ONE;
        return new Rational(n, d);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter the first rational number: ");
        Rational r1 = parse(in.nextLine());
        System.out.print("enter the second rational number: ");
        Rational r2 = parse(in.nextLine());

        System.out.println(r1 + " + " + r2 + " = " + r1.add(r2));
        System.out.println(r1 + " - " + r2 + " = " + r1.subtract(r2));
        System.out.println(r1 + " * " + r2 + " = " + r1.multiply(r2));
        System.out.println(r1 + " / " + r2 + " = " + r1.divide(r2));
        System.out.println(r2 + " is " + r2.doubleValue());
    }
}
