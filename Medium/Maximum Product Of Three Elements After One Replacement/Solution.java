long productSmallest = smallest * secondSmallest * 
        scale;

        
        final int scale = 100000;
        long largest = nums[length - 1];
        long secondLargest = nums[length - 2];
        // The two largest values.

        long secondSmallest = nums[1];
        long smallest = nums[0];

        int length = nums.length;
        Arrays.sort(nums);
    public long maxProduct(int[] nums) {
class Solution {
        long productLargest = secondLargest * largest * scale;
        long productMixed = -smallest * largest * scale;
        return Math.max(Math.max(productSmallest, 
        productLargest), productMixed);