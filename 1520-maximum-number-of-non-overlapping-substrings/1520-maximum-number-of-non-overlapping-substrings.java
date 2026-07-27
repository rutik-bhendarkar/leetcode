class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];

        Arrays.fill(first, n);

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            first[c] = Math.min(first[c], i);
            last[c] = i;
        }

        List<int[]> intervals = new ArrayList<>();

        for (int c = 0; c < 26; c++) {
            if (first[c] == n) continue;

            int l = first[c];
            int r = last[c];
            boolean ok = true;

            for (int i = l; i <= r && ok; i++) {
                int ch = s.charAt(i) - 'a';
                if (first[ch] < l) {
                    ok = false;
                    break;
                }
                r = Math.max(r, last[ch]);
            }

            if (ok) intervals.add(new int[]{l, r});
        }

        intervals.sort((a, b) -> a[1] - b[1]);

        List<String> ans = new ArrayList<>();
        int end = -1;

        for (int[] in : intervals) {
            if (in[0] > end) {
                ans.add(s.substring(in[0], in[1] + 1));
                end = in[1];
            }
        }

        return ans;
    }
}