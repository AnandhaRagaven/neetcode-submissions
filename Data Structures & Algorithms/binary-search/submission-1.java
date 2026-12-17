class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right){
            int mid = left + (right-left) / 2; // A note on mid = left + (right - left) / 2: it's equivalent to (left + right) / 2 but avoids integer overflow when the indices are large.

            if(nums[mid] == target){
                return mid;
            }
            else if(nums[mid] < target){
                left = mid +1;

            }else{
                right  = mid -1;
            }
        }

        return -1;
    }
}
