class Solution {
    public void sortColors(int[] nums) {
        int red_p = 0;
        int blue_p = nums.length-1;
            for(int i = 0;i < nums.length && i <= blue_p;i++){
            int current = nums[i];
            if(current == 0){
                swap(nums,red_p,i);
                red_p++;
            }
            if(current == 2){
                swap(nums,blue_p,i);
                blue_p--;
                i--;
            }
        }
    }
    public void swap(int[] nums,int l1,int l2){
        int temp = nums[l1];
        nums[l1] = nums[l2];
        nums[l2] = temp;
        
    }
}