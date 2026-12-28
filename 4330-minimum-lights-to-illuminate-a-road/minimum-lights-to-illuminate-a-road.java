class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] maxReach = new int[n];
        for (int i = 0; i < n; i++) {
            maxReach[i] = -1;
        }

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                if (right > maxReach[left]) {
                    maxReach[left] = right;
                }
            }
        }

        int added = 0;
        int covered = -1;
        int farthest = -1;

        for (int i = 0; i < n; i++) {
            if (maxReach[i] > farthest) {
                farthest = maxReach[i];
            }

            if (i > covered) {
                if (farthest >= i) {
                    covered = farthest;
                } else {
                    added++;
                    int newRight = Math.min(n - 1, i + 2);
                    covered = newRight;
                    if (newRight > farthest) {
                        farthest = newRight;
                    }
                }
            }
        }

        return added;
    }
}