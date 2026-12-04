class Solution {
    public int removeDuplicates(int[] nums) {
        

        int read = 0;
        for(int write=0; write<nums.length; write++){

            if(nums[read] != nums[write]){


                read++;
                nums[read] = nums[write];
            }
        }

        return read +  1;

    }
}