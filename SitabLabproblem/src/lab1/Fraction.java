package lab1;

public class Fraction {
	 private int numerator;
	    private int denominator;

	    public Fraction(int numerator, int denominator) {
	        this.numerator = numerator;
	        if (denominator != 0) {
	            this.denominator = denominator;
	        } else {
	            throw new IllegalArgumentException("Denominator cannot be zero.");
	        }
	    }

	    public void add(Fraction fraction) {
	        int newNumerator = this.numerator * fraction.denominator + fraction.numerator * this.denominator;
	        int newDenominator = this.denominator * fraction.denominator;
	        this.numerator = newNumerator;
	        this.denominator = newDenominator;
	        simplify();
	    }

	    public void simplify() {
	        int gcd = gcd(this.numerator, this.denominator);
	        this.numerator /= gcd;
	        this.denominator /= gcd;
	    }

	    private int gcd(int a, int b) {
	        if (b == 0) {
	            return a;
	        }
	        return gcd(b, a % b);
	    }

	    public String toString() {
	        return this.numerator + " / " + this.denominator;
	    }
	

	//public class FractionTest {
	    public static void main(String[] args) {
	        Fraction fraction1 = new Fraction(1, 4);
	        Fraction fraction2 = new Fraction(3, 5);

	        System.out.println("Fraction 1: " + fraction1);
	        System.out.println("Fraction 2: " + fraction2);

	        fraction1.add(fraction2);
	        System.out.println("After addition: " + fraction1);

	    }
	}