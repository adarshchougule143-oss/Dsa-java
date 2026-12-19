package Array;
import java.util.*;


class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int maxLength = 0;

        
        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {
                boolean isValid = true;

                for (int index = start; index <= end; index++) {
                    
                    if (nums[index] == 0) {
                        isValid = false;
                        break;
                    }
                }

                
                if (isValid) {
                    maxLength = Math.max(maxLength, end - start + 1);
                }
            }
        }

        return maxLength;
    }
}

public class Maximum_Consecutive_No {
    public static void main(String[] args) {
        int[] nums = {1, 1, 0, 1, 1, 1};

        Solution solution = new Solution();
        System.out.println(solution.findMaxConsecutiveOnes(nums));
    }
}