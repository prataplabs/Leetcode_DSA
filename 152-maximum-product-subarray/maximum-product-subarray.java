class Solution {
    public int maxProduct(int[] nums) {
        // int max = Integer.MIN_VALUE;
        // int prod = 1;

        // for(int i=0 ; i< nums.length ; i++){
        //     prod = Math.max(prod*nums[i], nums[i]);
        //    max = Math.max(prod, max);
        // }

        // return max;

        int left = 1;
        int right = 1;
        int ans = nums[0];

        for(int i=0 ; i<nums.length; i++){
            if(left == 0){
                left=1;
            }

            if(right == 0){
                right = 1;
            }

            left *= nums[i];
            right *= nums[nums.length-1-i];
            ans = Math.max(ans, Math.max(left, right));

        }
        
        return ans;
    }
}