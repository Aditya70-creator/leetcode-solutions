class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Calculate coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        int active = 0;
        int extraRight = -1;
        int count = 0;

        // Traverse the road
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0 && i > extraRight) {
                count++;

                // Place additional bulb at i + 1
                extraRight = Math.min(n - 1, i + 2);
            }
        }

        return count;
    }
}