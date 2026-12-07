package semestr1.practice08;

public class Matrix2D {
    protected double[][] data;
    private int rows;
    private int cols;

    public Matrix2D(double[][] source) {
        rows = source.length;
        cols = source[0].length;
        data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = source[i][j];
            }
        }
    }

    public int getRows() {
        return rows;
    }
    public int getCols() {
        return cols;
    }

    public double getElement(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            System.out.println("Помилка: індекс за межами матриці!");
            return 0.0;
        }
        return data[r][c];
    }

    public void setElement(int r, int c, double val) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            System.out.println("Помилка: індекс за межами матриці!");
            return;
        }
        data[r][c] = val;
    }

    public double getSum() {
        double sum = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum += data[i][j];
            }
        }
        return sum;
    }

    public double getMaxElement() {
        double max = data[0][0];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (data[i][j] > max) {
                    max = data[i][j];
                }
            }
        }
        return max;
    }

    protected String format2(double value) {
        long cents = Math.round(value * 100);
        String sign = "";
        if (cents < 0) {
            sign = "-";
            cents = -cents;
        }
        long whole = cents / 100;
        long fraction = cents % 100;
        String fractionText = "" + fraction;
        if (fraction < 10) {
            fractionText = "0" + fraction;
        }
        return sign + whole + "." + fractionText;
    }

    @Override
    public String toString() {
        String result = "";
        for (int i = 0; i < rows; i++) {
            result += "[";
            for (int j = 0; j < cols; j++) {
                result += "\t" + format2(data[i][j]);
            }
            result += "\t]";
            if (i < rows - 1) {
                result += "\n";
            }
        }
        return result;
    }
}
