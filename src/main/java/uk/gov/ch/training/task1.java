package uk.gov.ch.training;

public class task1 {
    public static void main(String[] args) {
        System.out.println(easterdate(2017));
        System.out.println(easterdate(1582));
        System.out.println(easterdate(2999));
    }

    public static String easterdate(int year){
        if (year >= 1582 && year <= 2999) {

            int a = year % 19;
            int b = (int) Math.floor(year / 100.0);
            int c = year % 100;
            int d = (int) Math.floor(b / 4.0);
            int e = b % 4;
            int f = (int) Math.floor((b + 8) / 25.0);
            int g = (int) Math.floor(b - f + 1) / 3;
            int h = (19 * a + b - d - g + 15) % 30;
            int s = (int) Math.floor(c / 4.0);
            int k = c % 4;
            int q = (32 + (2 * e) + (2 * s) - h - k) % 7;
            int m = (int) Math.floor((a + (11 * h) + (22 * q)) / 451.0);
            int calMonth = ((h + q - (7 * m) + 114) / 31);
            int calDay = ((h + q - (7 * m) + 114) % 31) + 1;

            String date = String.valueOf(year) + "/" + String.valueOf(calMonth) + "/" + String.valueOf(calDay);
            return date;
        }else {
            throw new IllegalArgumentException("year must be no small than 1582 and no greater than 2999");
        }
    }

}
