class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> result = new ArrayList<>(); 
        int[] pFreq = new int[26];
        int[] windowFreq = new int[26];

        if (p.length() > s.length()) {
            return result;
            }

        
        for(char ch : p.toCharArray())
        {
            pFreq[ch-'a']++;

        }
        int left = 0;
        int k = p.length();

        for(int right = 0;right<s.length();right++)
        {
            windowFreq[s.charAt(right) - 'a']++;


            if( right-left+1 > k)
            {
                windowFreq[s.charAt(left)-'a']--;
                left++;

            }

            if(right-left+1 == k)
            {
                if(Arrays.equals(pFreq,windowFreq))
                {
                    result.add(left);
                }
            }

        }

        return result;


        
    }
}