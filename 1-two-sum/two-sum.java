import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();   // value -> index

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            Integer j = seen.get(complement);           // one lookup instead of two
            if (j != null) {
                return new int[]{j, i};                 // earlier index first
            }
            seen.put(nums[i], i);                       // put AFTER the check
        }

        return new int[]{};                             // an answer is guaranteed
    }
}