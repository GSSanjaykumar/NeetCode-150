class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int[] sFreq = new int[26];
        int[] windowFreq = new int[26];

        int left = 0;

        if(s1.length() > s2.length())
        {
            return false;
        }

        for(char ch : s1.toCharArray())
        {
            sFreq[ch-'a']++;
        }

        for(int right =0;right<s2.length();right++)
        {
            windowFreq[s2.charAt(right)-'a']++;

            if(right-left+1 > s1.length())
            {
                windowFreq[s2.charAt(left)-'a']--;
                left++;

            }
            if(right-left+1 == s1.length())
            {
                if(Arrays.equals(sFreq,windowFreq))
                {
                    return true;
                }
            }
        }

        return false;
        
    }
}