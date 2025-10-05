import java.util.*;

public class Ex4 {
    public static void main(String[] args) {
        int[][] M = {
            {1, 0, 1, 1, 1},
            {1, 1, 1, 1, 1},
            {0, 1, 1, 1, 0}
        };
        findLargestRectangle(M);
    }

    static void findLargestRectangle(int[][] M) {
        int n = M.length;
        int m = M[0].length;
        int[] height = new int[m];
        int maxArea = 0;
        int topRow = 0, leftCol = 0, bottomRow = 0, rightCol = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (M[i][j] == 1) height[j]++;
                else height[j] = 0;
            }

            int[] res = largestRectangleInHistogram(height);
            int area = res[0];
            int start = res[1];
            int end = res[2];

            if (area > maxArea) {
                maxArea = area;
                topRow = i - (area / (end - start + 1)) + 1;
                bottomRow = i;
                leftCol = start;
                rightCol = end;
            }
        }

        System.out.println("Aire maximale : " + maxArea);
        System.out.println("Coordonnées : (" + topRow + "," + leftCol + ") → (" + bottomRow + "," + rightCol + ")");
    }

    static int[] largestRectangleInHistogram(int[] h) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0, start = 0, end = 0;
        int n = h.length;

        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : h[i];
            while (!stack.isEmpty() && currentHeight < h[stack.peek()]) {
                int height = h[stack.pop()];
                int right = i - 1;
                int left = stack.isEmpty() ? 0 : stack.peek() + 1;
                int area = height * (right - left + 1);
                if (area > maxArea) {
                    maxArea = area;
                    start = left;
                    end = right;
                }
            }
            stack.push(i);
        }
        return new int[]{maxArea, start, end};
    }
}
