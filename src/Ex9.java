import java.util.*;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez n : ");
        int n = sc.nextInt();

        int[][] M = new int[n][n];
        System.out.println("Entrez les éléments de la matrice :");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                M[i][j] = sc.nextInt();
            }
        }

        int diff = diagonalDifference(M);
        System.out.println("Résultat : " + diff);
    }

    static int diagonalDifference(int[][] M) {
        int n = M.length;
        int sommePrincipale = 0;
        int sommeSecondaire = 0;

        for (int i = 0; i < n; i++) {
            sommePrincipale += M[i][i];
            sommeSecondaire += M[i][n - 1 - i];
        }

        return Math.abs(sommePrincipale - sommeSecondaire);
    }
}
