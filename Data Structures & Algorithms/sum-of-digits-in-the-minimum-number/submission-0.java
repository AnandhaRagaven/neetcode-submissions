class Solution {
    public int sumOfDigits(int[] nums) {

        int min = nums[0];
        for (int num : nums) {
            min = Math.min(min, num);
        }

        int sum = 0;
        while (min > 0) {
            sum += min % 10;   // take the last digit
            min /= 10;         // drop it
        }

        return sum % 2 == 0 ? 1 : 0;

    }
}
