package uk.gov.ch.training;

public class Fraction {
        private int numerator;
        private int denominator;
    public static void main(String[] args) {


        System.out.println(SimpFraction(new Fraction(4,10)));
        System.out.println(SimpFraction(new Fraction(3,12)));
        System.out.println(SimpFraction(new Fraction(1, 1)));
        System.out.println(SimpFraction(new Fraction(3,1)));
        double test = new Fraction(1,2).multiply(new Fraction(1,2)).toDouble();
        System.out.println(test);
    }

    public Fraction(int num, int den) {
        numerator = num;
        denominator = den;
    }

    public Fraction multiply(Fraction other) {
        return new Fraction(
                this.numerator * other.numerator,
                this.denominator * other.denominator
        );
    }

    public Fraction divide(Fraction other) {
        return new Fraction(
                this.denominator * other.denominator,
                this.numerator * other.numerator
        );
    }

    public double toDouble() {
        return numerator / (double)denominator;
    }


    public static String SimpFraction(Fraction fraction){
        int num = fraction.numerator;
        int den = fraction.denominator;

        if (den == 0){
           throw new IllegalArgumentException("denominator cannot be zero");
       }

        if (num == den) {
            return "1";
        } else if (den ==1) {
            return String.valueOf(num);

        }else {
            int gcd = getGcd(num, den);

            int simpNum = num / gcd;
            int simpDen = den / gcd;

            return simpNum + "/" + simpDen;
        }
    }

    private static int getGcd(int a , int b){
        while (b != 0){
            int x = b;
            b = a % b;
            a = x;
        }
        return a;
    }

}
