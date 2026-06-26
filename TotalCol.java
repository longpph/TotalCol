import java.util.Scanner;

public class TotalCol {
    public static void main (String[] args) {
        double[][] matrix = {
            {1, 5, 3},
            {8, 4, 10},
            {7, 12, 6}
        };
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter col: ");
        int n = scanner.nextInt();

        if (n < 0 || n > matrix.length) {
            System.out.println("N must be between 0 and the array length.");
        }
        
        int total = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j <= n; j++) {
                if (j == n) {
                    total += matrix[i][j];
                }
            }
        }
        System.out.println("Result: " + total);
    }
}