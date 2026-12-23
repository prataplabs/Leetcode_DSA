class Solution {
    public int maximumCount(int[] nums) {
        int negc = 0;
        int posc = 0;

        for(int i=0; i < nums.length ; i++){
            if(nums[i] < 0){
                negc++;
            }else if(nums[i] > 0){
                posc++;
            }
        }

        return Math.max(negc , posc);
        
    }
}