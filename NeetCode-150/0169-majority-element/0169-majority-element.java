class Solution {
    public int majorityElement(int[] nums) {
         HashMap<Integer,Integer> map =  new HashMap<>();
         int maj = 0;
         int res = 0;

         for(int c:nums)
         {
            map.put(c,map.getOrDefault(c,0) +1);
            if(map.get(c) > maj)
            {   res = c;
                maj = map.get(c);
            } 

         }
         return res;
        


        
    }
}