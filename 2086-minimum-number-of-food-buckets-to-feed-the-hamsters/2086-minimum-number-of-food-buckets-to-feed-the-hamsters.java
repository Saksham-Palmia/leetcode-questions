
class Solution {
    public int minimumBuckets(String s) {
        int n = s.length(), ans = 0;
        int bucket = -2;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != 'H') continue;

            // Already fed by the previous bucket
            if (bucket == i - 1) continue;

            // Place bucket on the right
            if (i + 1 < n && s.charAt(i + 1) == '.') {
                bucket = i + 1;
                ans++;
            }
            // Place bucket on the left
            else if (i > 0 && s.charAt(i - 1) == '.') {
                bucket = i - 1;
                ans++;
            }
            else {
                return -1;
            }
        }

        return ans;
    }
}
