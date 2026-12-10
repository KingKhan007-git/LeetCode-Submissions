
import java.util.*;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 3; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < nums.length - 2; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int first = j + 1;
                int last = nums.length - 1;

                while (first < last) {

                    long sum = (long) nums[i] + nums[j]
                             + nums[first] + nums[last];

                    if (sum < target) {
                        first++;
                    }
                    else if (sum > target) {
                        last--;
                    }
                    else {
                        result.add(Arrays.asList(
                            nums[i], nums[j], nums[first], nums[last]
                        ));

                        first++;
                        last--;

                        while (first < last &&
                               nums[first] == nums[first - 1]) {
                            first++;
                        }

                        while (first < last &&
                               nums[last] == nums[last + 1]) {
                            last--;
                        }
                    }
                }
            }
        }

        return result;
    }
}
