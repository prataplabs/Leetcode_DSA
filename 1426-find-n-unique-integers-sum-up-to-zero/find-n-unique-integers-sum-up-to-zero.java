class Solution {
    public int[] sumZero(int n) {
        int[] ans = new int[n];
        if(n==1){
            ans[0] = 0;
            return ans ;

        }
        int count = 0;
        int i = 0;
        int j=1;
        if(n %2 == 0){
            while(count != n){
                ans[i] = j;
                i++;
                ans[i] = -j;
                i++;
                j++;
                count += 2;
            }
          
        }else{
            while(count < n-1){
                ans[i] = j;
                i++;
                ans[i] = -j;
                i++;
                j++;
                count += 2;
            }
            ans[i] = 0;
        }

        return ans;
        
    }
}