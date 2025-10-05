import java.util.*;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        while (sc.hasNextInt()) {
            list.add(sc.nextInt());
        }
        int n = list.size();
        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = list.get(i);

        if (isCircularPermutation(t))
            System.out.println("Oui, c'est une permutation circulaire valide !");
        else
            System.out.println("Non, ce n'est pas une permutation circulaire.");
    }

    static boolean isCircularPermutation(int[] t) {
        int n = t.length;
        boolean[] seen = new boolean[n + 1];

        for (int x : t) {
            if (x < 1 || x > n || seen[x]) return false;
            seen[x] = true;
        }

        int start = -1;
        for (int i = 0; i < n; i++) {
            if (t[i] == 1) {
                start = i;
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            int expected = i + 1;
            int current = t[(start + i) % n];
            if (current != expected) return false;
        }

        return true;
    }
}
