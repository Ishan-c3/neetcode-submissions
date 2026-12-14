
class Solution {
    public boolean hasDuplicate(int[] nums) {

        for(int left = 0; left < nums.length; left++){
            int right = nums.length - 1;
            while(left < right){
                if(nums[left] == nums[right]){
                    return true;
                }else{
                    right--;
                }
            }
        }

        return false;
    }
}