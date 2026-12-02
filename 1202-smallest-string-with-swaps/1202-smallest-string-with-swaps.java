
import java.util.*;

class Solution {

    int[] parent, size;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (size[px] < size[py]) {
            int temp = px;
            px = py;
            py = temp;
        }

        parent[py] = px;
        size[px] += size[py];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Build connected components
        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        // Identify component roots using BitSet
        BitSet isRoot = new BitSet(n);

        for (int i = 0; i < n; i++) {
            isRoot.set(find(i));
        }

        // Store characters and indices by component
        StringBuilder[] chars = new StringBuilder[n];

        List<Integer>[] indices = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            int root = find(i);

            if (chars[root] == null) {
                chars[root] = new StringBuilder();
                indices[root] = new ArrayList<>();
            }

            chars[root].append(s.charAt(i));
            indices[root].add(i);
        }

        char[] result = s.toCharArray();

        // Sort each component and rebuild string
        for (int root = isRoot.nextSetBit(0);
             root >= 0;
             root = isRoot.nextSetBit(root + 1)) {

            char[] arr = chars[root].toString().toCharArray();
            Arrays.sort(arr);

            List<Integer> idx = indices[root];

            for (int j = 0; j < idx.size(); j++) {
                result[idx.get(j)] = arr[j];
            }
        }

        return new String(result);
    }
}
