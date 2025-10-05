import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] t = new int[1000];
        int n = 0;

        while (sc.hasNextInt()) {
            t[n++] = sc.nextInt();
        }

        System.out.println(longestIncreasingSubsequence(t, n));
    }

    static int longestIncreasingSubsequence(int[] t, int n) {
        int[] dp = new int[n];
        int max = 1;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;  
            for (int j = 0; j < i; j++) {
                if (t[j] < t[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            max = Math.max(max, dp[i]);
        }

        return max;
    }
}
