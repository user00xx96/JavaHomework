package semestr1.practice08;

public class Task4MatrixHierarchy {
    public static void main(String[] args) {
        System.out.println("================ ІЄРАРХІЯ МАТРИЦЬ ТА СЛАР ================");
        System.out.println("--- 1. Квадратна матриця 3x3 (SquareMatrix) ---");
        double[][] square = {{2, 1, 0}, {1, 3, 1}, {0, 1, 2}};
        SquareMatrix squareMatrix = new SquareMatrix(square);
        System.out.println(squareMatrix);
        System.out.println();

        System.out.println("--- 2. Розв'язувач системи Крамера (CramerMatrixSolver 2x2) ---");
        double[][] a2 = {{2, 3}, {4, -1}};
        double[] b2 = {8, 2};
        CramerMatrixSolver solver2 = new CramerMatrixSolver(a2, b2);
        System.out.println(solver2);
        System.out.println();

        System.out.println("--- 3. Розв'язувач системи Крамера (CramerMatrixSolver 3x3) ---");
        double[] b3 = {3, 5, 3};
        CramerMatrixSolver solver3 = new CramerMatrixSolver(square, b3);
        System.out.println(solver3);
        System.out.println("==========================================================");
    }
}
