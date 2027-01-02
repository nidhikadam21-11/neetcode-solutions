class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int l = 0;

        int max_freq = 0;

        int count = 0;

        for (int r=0 ; r< s.length() ;r++){
            char ch = s.charAt(r);
            freq[ ch -'A']++;

            max_freq = Math.max(max_freq, freq[ch - 'A']);

            int windowlength = r - l + 1;

            if ( windowlength - max_freq > k){
                freq[s.charAt(l) - 'A']--;
                l ++;

            }
            count = Math.max(count , r - l +1);
        }
        return(count); 
    }
}
