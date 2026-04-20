import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode Medium (Sorting category): https://leetcode.com/problems/3sum
 */
public class Sorting3Sum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[right] + nums[left];

                if (sum == 0) {
                    List<Integer> triple = Arrays.asList(nums[i], nums[left], nums[right]);
                    results.add(triple);
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return results;
    }
}
