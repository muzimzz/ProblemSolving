package med;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> answerList = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;

        for (int i = 0; i <= n - 3; i++) {

            if (nums[i] > 0) break;
            if (i != 0 && nums[i] == nums[i-1]) continue;

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                if (left != i+1 && nums[left] == nums[left-1]) {
                    left++;
                    continue;
                }

                if (right != n-1 && nums[right] == nums[right+1]) {
                    right--;
                    continue;
                }

                if (nums[left] + nums[right] + nums[i] == 0) {
                    List<Integer> answer = new ArrayList<>();
                    answer.add(nums[i]);
                    answer.add(nums[left]);
                    answer.add(nums[right]);
                    answerList.add(answer);
                    left++;
                } else if (nums[left] + nums[right] + nums[i] > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }

        return answerList;
    }
}
