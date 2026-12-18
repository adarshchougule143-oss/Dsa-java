package Array;
import java.util.Arrays;
 
class Solution {
    public int secondLargest(int[] nums) {
        int n = nums.length;
 
        
        if (n < 2) {
            return -1;
        }
 
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
 
        int largest = sortedNums[n - 1];
 
        
        for (int index = n - 2; index >= 0; index--) {
 
            if (sortedNums[index] < largest) {
                return sortedNums[index];
            }
        }
 
        
        return -1;
    }
}
 
public class Second_largest_element {
    public static void main(String[] args) {
        int[] nums = {8, 8, 5, 3, 5};
 
        Solution solution = new Solution();
        System.out.println(solution.secondLargest(nums));
    }
}

