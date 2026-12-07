package semestr1.practice06.Task1;

public class Task1Fraction {
    public static void main(String[] args) {
        Fraction frac = new Fraction();
        frac.setValues(8,12);

        System.out.println("=== КАЛЬКУЛЯТОР ЗВИЧАЙНИХ ДРОБІВ ===");
        System.out.print("Дріб 1: " );
        frac.printFraction();
        System.out.println();
        frac.simplify();
        System.out.print("Після скорочення: ");
        frac.printFraction();
        System.out.println(" (десятковий вигляд: " + Math.round(frac.toDecimal() * 10000) / 10000.0 + ")");
        System.out.println();
        System.out.println("Додаємо дріб 3/4 до 2/3...");

        int a = frac.getNumerator();
        int b = frac.getDenominator();
        int c = 3;
        int d = 4;

        System.out.println("Формула: " + a + "/" + b + " + " + c + "/" + d + " = (" + a + "*" + d + " + " + c + "*" + b + ") / (" + b + "*" + d + ") = " + (a * d + c * b) + "/" + (b * d));
        frac.add(3, 4);
        System.out.print("Результат додавання: ");
        frac.printFraction();
        System.out.println(" (десятковий вигляд: " + Math.round(frac.toDecimal() * 10000) / 10000.0 + ")");
        System.out.println("=====================================");

    }
}
