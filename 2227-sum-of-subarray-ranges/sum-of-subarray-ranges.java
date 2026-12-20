class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;

        for(int i=0 ;i<nums.length -1 ; i++){
            long max = nums[i];
            long min = nums[i];

            for(int j=i+1 ; j<nums.length ; j++){
                if(max < nums[j]){
                    max = nums[j];

                }else if(min > nums[j]){
                    min = nums[j];

                }
                
                sum += (max - min);
            }
        }

        return sum;
        
    }
}