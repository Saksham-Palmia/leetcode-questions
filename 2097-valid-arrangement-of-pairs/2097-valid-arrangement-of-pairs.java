
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;

        // Coordinate compression
        int[] values = new int[2 * n];
        for (int i = 0; i < n; i++) {
            values[2 * i] = pairs[i][0];
            values[2 * i + 1] = pairs[i][1];
        }

        int[] sorted = values.clone();
        Arrays.sort(sorted);

        int m = 0;
        for (int x : sorted) {
            if (m == 0 || sorted[m - 1] != x) {
                sorted[m++] = x;
            }
        }

        // Map original values to compressed indices
        for (int i = 0; i < 2 * n; i++) {
            values[i] = Arrays.binarySearch(sorted, 0, m, values[i]);
        }

        int[] head = new int[m];
        int[] degree = new int[m];
        int[] next = new int[n];
        int[] to = new int[n];

        Arrays.fill(head, -1);

        for (int i = 0; i < n; i++) {
            int u = values[2 * i];
            int v = values[2 * i + 1];

            to[i] = v;
            next[i] = head[u];
            head[u] = i;

            degree[u]++;
            degree[v]--;
        }

        int start = values[0];

        for (int i = 0; i < m; i++) {
            if (degree[i] == 1) {
                start = i;
                break;
            }
        }

        // Iterative Hierholzer
        int[] stack = new int[n + 1];
        int[] path = new int[n + 1];

        int top = 0, size = n;

        stack[0] = start;

        while (top >= 0) {
            int u = stack[top];
            int edge = head[u];

            if (edge != -1) {
                head[u] = next[edge];
                stack[++top] = to[edge];
            } else {
                path[size--] = stack[top--];
            }
        }

        int[][] ans = new int[n][2];

        for (int i = 0; i < n; i++) {
            ans[i][0] = sorted[path[i]];
            ans[i][1] = sorted[path[i + 1]];
        }

        return ans;
    }
}
