class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int max = 0;
        int[] list = new int[26];
        int maxf = 0;
        
        for (int right = 0; right < s.length(); right++) 
        {   
            list[s.charAt(right)-'A']++;
            maxf = Math.max(maxf,list[s.charAt(right)-'A']);
            
            while((right-left+1) - maxf > k)
            {
                list[s.charAt(left)-'A']--;
                left++;
                
            }

            max = Math.max(max,right-left+1);
        }

        return max;

        
        
    }
}