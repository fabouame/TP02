import java.util.*;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        while (sc.hasNextInt()) {
            list.add(sc.nextInt());
        }

        int n = list.size();
        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = list.get(i);

        findMissingNumbers(t);
    }

    static void findMissingNumbers(int[] t) {
        int n = t.length;
        boolean[] seen = new boolean[n + 1];

        for (int x : t) {
            if (x >= 1 && x <= n)
                seen[x] = true;
        }

        System.out.print("Nombres manquants : ");
        boolean aucun = true;
        for (int i = 1; i <= n; i++) {
            if (!seen[i]) {
                System.out.print(i + " ");
                aucun = false;
            }
        }

        if (aucun)
            System.out.print("aucun");
        System.out.println();
    }
}
