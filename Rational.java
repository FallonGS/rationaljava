import java.math.BigInteger;

public class Rational extends Number implements Comparable<Rational> {
    private final BigInteger numerator;
    private final BigInteger denominator;

    public Rational() {
        this(BigInteger.ZERO, BigInteger.ONE);
    }

    public Rational(BigInteger numerator, BigInteger denominator) {
        if (denominator.equals(BigInteger.ZERO)) {
            throw new IllegalArgumentException("denominator cant be zero");
        }

        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }
        BigInteger gcd = numerator.gcd(denominator);
        if (!gcd.equals(BigInteger.ONE)) {
            numerator = numerator.divide(gcd);
            denominator = denominator.divide(gcd);
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public BigInteger getNumerator() {
        return numerator;
    }

    public BigInteger getDenominator() {
        return denominator;
    }

    public Rational add(Rational r) {
        BigInteger n = numerator.multiply(r.denominator).add(r.numerator.multiply(denominator));
        BigInteger d = denominator.multiply(r.denominator);
        return new Rational(n, d);
    }

    public Rational subtract(Rational r) {
        BigInteger n = numerator.multiply(r.denominator).subtract(r.numerator.multiply(denominator));
        BigInteger d = denominator.multiply(r.denominator);
        return new Rational(n, d);
    }

    public Rational multiply(Rational r) {
        return new Rational(numerator.multiply(r.numerator), denominator.multiply(r.denominator));
    }

    public Rational divide(Rational r) {
        if (r.numerator.equals(BigInteger.ZERO)) {
            throw new ArithmeticException("divide by zero");
        }
        return new Rational(numerator.multiply(r.denominator), denominator.multiply(r.numerator));
    }

    @Override
    public int compareTo(Rational r) {
        BigInteger left = numerator.multiply(r.denominator);
        BigInteger right = r.numerator.multiply(denominator);
        return left.compareTo(right);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Rational)) return false;
        Rational r = (Rational) obj;
        return numerator.equals(r.numerator) && denominator.equals(r.denominator);
    }

    @Override
    public int hashCode() {
        return numerator.hashCode() * 31 + denominator.hashCode();
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    @Override
    public int intValue() {
        return toBigDecimal().intValue();
    }

    @Override
    public long longValue() {
        return toBigDecimal().longValue();
    }

    @Override
    public float floatValue() {
        return toBigDecimal().floatValue();
    }

    @Override
    public double doubleValue() {
        return toBigDecimal().doubleValue();
    }

    private java.math.BigDecimal toBigDecimal() {
        java.math.BigDecimal n = new java.math.BigDecimal(numerator);
        java.math.BigDecimal d = new java.math.BigDecimal(denominator);
        return n.divide(d, 20, java.math.RoundingMode.HALF_UP);
    }
}
