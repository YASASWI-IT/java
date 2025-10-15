public class SymmetricMatrix {
    public static void main(String[] args) {
        int[][] matrix = { {1, 2, 3}, {2, 5, 6}, {3, 6, 9} };
        boolean isSymmetric = true;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    isSymmetric = false;
                    break;
                }
            }
        }
        System.out.println(isSymmetric ? "Symmetric" : "Not symmetric");
    }
}