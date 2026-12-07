class Solution {
    public int missingNumber(int[] nums) {

        HashSet<Integer> ans = new HashSet<>();

        for(int i=0; i<nums.length; i++){

            ans.add(nums[i]);
        }

        for(int i=0; i<=nums.length; i++){

            if(!ans.contains(i)){
                return i;
            }
        }
        return -1;
    }
}