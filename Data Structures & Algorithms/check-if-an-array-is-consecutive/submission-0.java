class Solution {
    public boolean isConsecutive(int[] nums) {

        int n = nums.length;

        if (n == 0) return false;

        HashSet<Integer> set = new HashSet<Integer>();

        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
        for(int num: nums){
            if(!set.add(num)) return false;
            min = Math.min(min,num);
            max = Math.max(max,num);
        }

        return  max - min == n - 1;

    }
}
