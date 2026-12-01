class Solution {
    public boolean detectCapitalUse(String word) {
        int len = word.length();
        int cap = 0;


        for(int i = 0;i<len;i++)
        {
            if(Character.isUpperCase(word.charAt(i)))
            {
                cap +=1;
            }
            
        }



        if(cap == len || cap ==0)
        {
            return true;
        }

        else if(cap==1)
        {
            if(Character.isUpperCase(word.charAt(0)))
            {
                return true;
            }
            else
            {
                return false;
            }
        }
        else
        {
            return false;
        }
        
    }
}