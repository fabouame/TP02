import java.util.*;

public class Ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        while (sc.hasNextInt()) {
            list.add(sc.nextInt());
        }
        int[] t = list.stream().mapToInt(Integer::intValue).toArray();

        int res = majorityElement(t);
        System.out.println(res);
    }

    static int majorityElement(int[] t) {
        int candidat = 0, count = 0;

        for (int x : t) {
            if (count == 0) {
                candidat = x;
                count = 1;
            } else if (x == candidat) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int x : t)
            if (x == candidat) count++;

        return (count > t.length / 2) ? candidat : -1;
    }
}
