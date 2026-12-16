class Solution {
    public int search(int[] nums, int target) {
        int o = findMin(nums);
        int l = 0; int r = o;

        while (l <= r) {
            int m = (r+l)/2;
            if (nums[m]==target) {return m;}
            if (nums[m]<target) {l = m+1;}
            else {r = m-1;}
        }
        l = o; r = nums.length-1;
        while (l <= r) {
            int m = (r+l)/2;
            if (nums[m]==target) {return m;}
            if (nums[m]<target) {l = m+1;}
            else {r = m-1;}
        }
        return -1;
    }

    public int findMin(int[] nums) {
        int l = 0; int r = nums.length - 1;
        while (l<r) {
            int m = l + (r-l)/2;
            if (nums[m] < nums[r]) {
                r=m;
            } else {
                l = m + 1;
            }
        }
        return l;
    }
}
