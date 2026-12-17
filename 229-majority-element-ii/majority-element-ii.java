import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int n = nums.length;

        int cand1 = 0, cand2 = 0;
        int cnt1 = 0, cnt2 = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i];

            if (val == cand1) {
                cnt1++;
            } else if (val == cand2) {
                cnt2++;
            } else if (cnt1 == 0) {
                cand1 = val;
                cnt1 = 1;
            } else if (cnt2 == 0) {
                cand2 = val;
                cnt2 = 1;
            } else {
                cnt1--;
                cnt2--;
            }
        }

        cnt1 = 0;
        cnt2 = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i];
            if (val == cand1) {
                cnt1++;
            } else if (val == cand2) {
                cnt2++;
            }
        }

        if (cnt1 > n / 3) {
            result.add(cand1);
        }
        if (cnt2 > n / 3) {
            result.add(cand2);
        }

        return result;
    }
}