package review;

/**
 * Υπολογιζει την απολυτη (abs) διαφορα μεταξυ του αθροισματος των στοιχειων τησ
 * κυριας διαγωνιου και του αθροισματος των στοιχειων την δευτερευουσας διαγωνιου ενος πινακα.
 */
public class DiagonalDiff {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 14, 15},
                {2, 1, 8},
                {3, 3, 1}
        };
    }

    public static int getDiagonalDiff(int[][] matrix) {
        int diagonalA = 0;
        int diagonalB = 0;
        int diff = 0;

        for (int i = 0; i < matrix.length; i++) {
            diagonalA += matrix[i][i];
            diagonalB += matrix[i][matrix.length - 1 - i];
        }

        return Math.abs(diagonalA - diagonalB);
    }
}
