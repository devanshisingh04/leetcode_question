class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] d = new int[n];

        // Step 1: Mark existing bulb ranges
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {

                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                d[l]++;

                if (r + 1 < n) {
                    d[r + 1]--;
                }
            }
        }

        // Step 2: Find dark positions
        int sum = 0;
        int count = 0;
        int ans = 0;

        for (int x : d) {

            sum += x;

            if (sum == 0) {
                count++;
            } 
            else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }

        ans += (count + 2) / 3;

        return ans;
    }
}