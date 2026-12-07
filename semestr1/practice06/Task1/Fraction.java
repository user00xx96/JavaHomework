package semestr1.practice06.Task1;

public class Fraction {
    private int numerator;
    private int denominator;

    public void setValues(int num, int den){
        if (den == 0){
            System.out.println("Помилка: знаменник не може дорівнювати 0!");
            numerator = num;
            denominator = 1;
        }
        else if (den < 0){
            numerator = -num;
            denominator = -den;
        }
        else {
            numerator = num;
            denominator = den;
        }
    }
    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    private int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public void simplify(){
        int g = gcd(numerator, denominator);
        numerator /= g;
        denominator /= g;
    }

    public double toDecimal(){
        return (double) numerator / denominator;
    }

    public void add(int otherNum, int otherDen){
        numerator = numerator * otherDen + otherNum * denominator;
        denominator *= otherDen;
        simplify();
    }

    public void printFraction(){
        if (denominator == 1)
            System.out.print(numerator);
        else {
            System.out.print(numerator + "/" + denominator);
        }
    }

}
