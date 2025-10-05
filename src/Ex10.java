import java.util.*;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] M = new int[3][3];

        System.out.println("Entrez les 9 nombres de la matrice 3x3 :");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                M[i][j] = sc.nextInt();
            }
        }

        if (isMagicSquare(M))
            System.out.println("✅ La matrice est magique !");
        else
            System.out.println("❌ La matrice n'est pas magique.");
    }

    static boolean isMagicSquare(int[][] M) {
        int magicSum = 0;

        for (int j = 0; j < 3; j++)
            magicSum += M[0][j];

        for (int i = 1; i < 3; i++) {
            int sumRow = 0;
            for (int j = 0; j < 3; j++)
                sumRow += M[i][j];
            if (sumRow != magicSum)
                return false;
        }

        for (int j = 0; j < 3; j++) {
            int sumCol = 0;
            for (int i = 0; i < 3; i++)
                sumCol += M[i][j];
            if (sumCol != magicSum)
                return false;
        }

        int diag1 = M[0][0] + M[1][1] + M[2][2];
        int diag2 = M[0][2] + M[1][1] + M[2][0];

        return (diag1 == magicSum && diag2 == magicSum);
    }
}
