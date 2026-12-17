class Solution {
    public int maxProduct(int[] nums) {
        if (nums.length==1) {return nums[0];}
        int global = nums[0];
        int max = nums[0];
        int min = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            int tempMax = max;
            max = Math.max(Math.max(tempMax*num, min*num), num);
            min = Math.min(Math.min(tempMax*num, min*num), num);
            global = Math.max(global, max);

        }
        return global;
    }
}

