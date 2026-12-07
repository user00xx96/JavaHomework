package semestr1.practice08;

public class CramerMatrixSolver extends SquareMatrix {
    private double[] freeTerms;

    public CramerMatrixSolver(double[][] coefficients, double[] freeTerms) {
        super(coefficients);
        this.freeTerms = new double[freeTerms.length];
        for (int i = 0; i < freeTerms.length; i++) {
            this.freeTerms[i] = freeTerms[i];
        }
    }

    public double[] solve() {
        double det = getDeterminant();
        if (Math.abs(det) < 1e-9) {
            System.out.println("Система не має єдиного розв'язку (det = 0)!");
            return new double[0];
        }

        int n = getDimension();
        double[] roots = new double[n];
        for (int k = 0; k < n; k++) {
            double[][] temp = new double[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (j == k) {
                        temp[i][j] = freeTerms[i];
                    } else {
                        temp[i][j] = data[i][j];
                    }
                }
            }
            SquareMatrix replaced = new SquareMatrix(temp);
            roots[k] = replaced.getDeterminant() / det;
        }
        return roots;
    }

    public boolean check(double[] roots) {
        int n = getDimension();
        for (int i = 0; i < n; i++) {
            double sum = 0;
            for (int j = 0; j < n; j++) {
                sum += data[i][j] * roots[j];
            }
            if (Math.abs(sum - freeTerms[i]) > 1e-6) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        int n = getDimension();
        String result = "Розширена матриця системи [A | B]:\n";
        for (int i = 0; i < n; i++) {
            result += "[";
            for (int j = 0; j < n; j++) {
                result += "\t" + format2(data[i][j]);
            }
            result += "\t|\t" + format2(freeTerms[i]) + "\t]\n";
        }
        result += "Головний визначник det(A) = " + format2(getDeterminant()) + "\n";

        double[] roots = solve();
        if (roots.length == 0) {
            result += "Розв'язок системи: немає єдиного розв'язку";
            return result;
        }
        result += "Розв'язок системи: ";
        for (int i = 0; i < roots.length; i++) {
            result += "x" + (i + 1) + " = " + format2(roots[i]);
            if (i < roots.length - 1) {
                result += ", ";
            }
        }
        if (check(roots)) {
            result += " (Перевірка пройдена!)";
        }
        else {
            result += " (Перевірка не пройдена!)";
        }
        return result;
    }
}
