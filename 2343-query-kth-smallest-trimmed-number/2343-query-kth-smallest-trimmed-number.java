class Solution {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        int n = nums.length, m = nums[0].length();
        int max = 0;

        for (int[] q : queries)
            max = Math.max(max, q[1]);

        int[][] idx = new int[max + 1][n];

        for (int i = 0; i < n; i++)
            idx[0][i] = i;

        for (int t = 1; t <= max; t++) {
            int[] count = new int[10];

            for (int i : idx[t - 1])
                count[nums[i].charAt(m - t) - '0']++;

            int sum = 0;
            for (int i = 0; i < 10; i++) {
                int c = count[i];
                count[i] = sum;
                sum += c;
            }

            for (int i : idx[t - 1]) {
                int d = nums[i].charAt(m - t) - '0';
                idx[t][count[d]++] = i;
            }
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++)
            ans[i] = idx[queries[i][1]][queries[i][0] - 1];

        return ans;

    }
}