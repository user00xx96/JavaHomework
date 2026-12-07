package semestr1.practice06.Task2;

public class Task2QuadraticEquation {
    public static void main(String[] args) {
        QuadraticEquation eq = new QuadraticEquation();
        System.out.println("=== РОЗВ'ЯЗУВАЧ КВАДРАТНИХ РІВНЯНЬ ===");
        System.out.println("Тест 1:");
        eq.setCoefficients(1, -5, 6);
        eq.printSolution();
        System.out.println("--------------------------------------");
        System.out.println("Тест 2:");
        eq.setCoefficients(1, -4, 4);
        eq.printSolution();
        System.out.println("--------------------------------------");
        System.out.println("Тест 3:");
        eq.setCoefficients(1, 2, 5);
        eq.printSolution();
        System.out.println("======================================");
    }
}
