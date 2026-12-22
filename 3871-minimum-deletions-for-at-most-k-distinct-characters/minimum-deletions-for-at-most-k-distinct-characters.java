class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(int i=0 ; i<s.length() ; i++){
            char c = s.charAt(i);
            freq[c-'a']++;
        }

        Arrays.sort(freq);

        int unq = 0;
        int ans = 0;

        for(int i=0 ; i<freq.length ; i++){
            if(freq[i] > 0){
                unq++;
            }
        }

        for(int i=0; i<freq.length && unq > k ; i++){
            if(freq[i] > 0){
                ans += freq[i];
                unq--;

            }
            
        }

        

        return ans;
        
    }
}