import java.util.*;

public class Ex2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        while (sc.hasNextInt()) {
            list.add(sc.nextInt());
        }
        int n = list.size();
        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = list.get(i);

        List<Integer> pivots = findPivots(t);
        if (pivots.isEmpty())
            System.out.println("Aucun pivot");
        else {
            System.out.print("Pivots : ");
            for (int i = 0; i < pivots.size(); i++) {
                if (i > 0) System.out.print(", ");
                System.out.print(pivots.get(i));
            }
        }
    }

    static List<Integer> findPivots(int[] t) {
        int n = t.length;
        int[] maxLeft = new int[n];
        int[] minRight = new int[n];

        maxLeft[0] = t[0];
        for (int i = 1; i < n; i++)
            maxLeft[i] = Math.max(maxLeft[i - 1], t[i]);

        minRight[n - 1] = t[n - 1];
        for (int i = n - 2; i >= 0; i--)
            minRight[i] = Math.min(minRight[i + 1], t[i]);

        List<Integer> pivots = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            boolean okLeft = (i == 0) || (maxLeft[i - 1] <= t[i]);
            boolean okRight = (i == n - 1) || (minRight[i + 1] >= t[i]);
            if (okLeft && okRight)
                pivots.add(t[i]);
        }

        return pivots;
    }
}
