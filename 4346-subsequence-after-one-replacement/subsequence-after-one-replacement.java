class Solution {
    public boolean canMakeSubsequence(String s, String t) {

       int n = s.length();
        int m = t.length();

        if(n > m){
            return false;
        }

        int[] pre = new int[m+1];
        int i = 0;

        for(int j=0; j<m; j++){
            if(i<n && s.charAt(i) == t.charAt(j)){
                i++;
            }
            pre[j+1] = i;
        }

        int[] suf = new int[m+1];
        i=n-1;

        for(int j= m-1 ;j>=0; j--){
            if(i >=0 && s.charAt(i) == t.charAt(j)){
                i--;
            }
            suf[j] = n-1-i;
        }

        if(pre[m] == n){
            return true;
        }

        for(int j=0; j<m; j++){
            int left = pre[j];
            int right = suf[j+1];

            if(left +1 + right >= n){
                return true;
            }
        }

        return false;
        
    }
}