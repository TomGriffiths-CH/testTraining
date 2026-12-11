package uk.gov.ch.training;

public class Fraction {

    public static void main(String[] args) {
        System.out.println(Fraction(4,10));
        System.out.println(Fraction(3,12));
        System.out.println(Fraction(1,1));
        System.out.println(Fraction(3,1));
    }

    public static String Fraction(int num, int den){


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
