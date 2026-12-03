class Solution {
    public int removeDuplicates(int[] nums) {
        
        int read = 0;
        for(int write = 1; write < nums.length; write++){

            if(nums[write] != nums[read]){
                read++;

                nums[read] = nums[write];
            }
        }
            return read + 1;
    }
}