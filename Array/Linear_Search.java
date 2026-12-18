package Array;
class Solution{
    public int linearSearch(int[] nums,int target){
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                return i;
            }
        } return -1;
    }
}

public class Linear_Search {
    public static void main(String[] args){
        int [] nums = {4,67,43,23,1,2,56,89};
        int target=2;

        Solution solution = new Solution();
        int answer = solution.linearSearch(nums,target);

        System.out.println("Index: "+ answer);
    }
    
}
