package semestr1.practice08;

public class SquareMatrix extends Matrix2D{


    public SquareMatrix(double[][] source) {
        super(source);
        if (getRows() != getCols()) {
            System.out.println("Попередження: матриця не квадратна!");
        }
    }

    public int getDimension() {
        return getRows();
    }

    public double getTrace() {
        double trace = 0;
        for (int i = 0; i < getDimension(); i++) {
            trace += data[i][i];
        }
        return trace;
    }

    public boolean isSymmetric() {
        int n = getDimension();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (data[i][j] != data[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public double getDeterminant() {
        int n = getDimension();
        if (n == 2) {
            return data[0][0] * data[1][1] - data[0][1] * data[1][0];
        }
        if (n == 3) {
            double plus = data[0][0] * data[1][1] * data[2][2] + data[0][1] * data[1][2] * data[2][0] + data[0][2] * data[1][0] * data[2][1];
            double minus = data[0][2] * data[1][1] * data[2][0] + data[0][0] * data[1][2] * data[2][1] + data[0][1] * data[1][0] * data[2][2];
            return plus - minus;
        }
        return 0.0;
    }


    @Override
    public String toString() {
        int n = getDimension();
        return super.toString() + "\nХарактеристики SquareMatrix: Розмір = " + n + "x" + n + " | Слід (Trace) = " + format2(getTrace()) + " | Симетрична = " + isSymmetric() + " | det(A) = " + format2(getDeterminant());
    }
}
