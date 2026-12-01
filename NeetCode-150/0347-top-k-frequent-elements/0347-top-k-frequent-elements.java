import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

    HashMap<Integer,Integer> map = new HashMap<>();

    for(int x : nums)
    {
        map.put(x,map.getOrDefault(x,0)+1);
    }

    List<Integer>[] Bucket = new ArrayList[nums.length+1];

    for(int key : map.keySet())
    {   
    
        int freq = map.get(key);
        if(Bucket[freq] == null)
        {
            Bucket[freq] = new ArrayList<>();
        }
        Bucket[freq].add(key);
    }

    int[] result = new int[k];
    int index = 0;

    for(int i = Bucket.length -1;i>=0;i--)
    {
        if(Bucket[i] != null)
        {
            for(int num : Bucket[i])
            {
            result[index] = num;
            index++;

            if(index == k)
            {
                return result;
            }
            }
        }
    }

    return result;
        
    }
}