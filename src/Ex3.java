import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez n : ");
        int n = sc.nextInt();

        int[][] m = spiralMatrix(n);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", m[i][j]);
            }
            System.out.println();
        }
    }

    static int[][] spiralMatrix(int n) {
        int[][] m = new int[n][n];
        int num = 1;
        int top = 0, bottom = n - 1, left = 0, right = n - 1;

        while (num <= n * n) {
            for (int j = left; j <= right && num <= n * n; j++)
                m[top][j] = num++;
            top++;

            for (int i = top; i <= bottom && num <= n * n; i++)
                m[i][right] = num++;
            right--;

            for (int j = right; j >= left && num <= n * n; j--)
                m[bottom][j] = num++;
            bottom--;

            for (int i = bottom; i >= top && num <= n * n; i--)
                m[i][left] = num++;
            left++;
        }

        return m;
    }
}
