class Solution {
    public int[] twoSum(int[] nums, int target) {
        int start = 0;
        while(true){
            for(int end = nums.length - 1;end > start;end--){
            if(nums[start] + nums[end] == target){
                return new int[] {start,end};
            }
            }
            start++;
        }

        
    }
}