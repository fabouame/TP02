import java.util.*;

public class Ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        while (sc.hasNextInt()) {
            list.add(sc.nextInt());
        }
        int[] t = list.stream().mapToInt(Integer::intValue).toArray();

        maxSubarrayKadane(t);
    }

    static void maxSubarrayKadane(int[] t) {
        int maxCourant = t[0];
        int maxGlobal = t[0];
        int start = 0, end = 0, s = 0;

        for (int i = 1; i < t.length; i++) {
            if (t[i] > maxCourant + t[i]) {
                maxCourant = t[i];
                s = i; 
            } else {
                maxCourant += t[i];
            }

            if (maxCourant > maxGlobal) {
                maxGlobal = maxCourant;
                start = s;
                end = i;
            }
        }

        System.out.println("Somme maximale : " + maxGlobal);
        System.out.print("Sous-tableau : ");
        for (int i = start; i <= end; i++) {
            System.out.print(t[i] + (i < end ? " " : ""));
        }
        System.out.println();
    }
}
