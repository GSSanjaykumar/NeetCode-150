class TimeMap {

    class pairs
    {
        String value;
        int timestamp;

        pairs(String value,int timestamp)
        {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    HashMap<String,List<pairs>> map ;

    public TimeMap() {
        map = new HashMap<>();
        
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new pairs(value,timestamp));
        
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))
        {
            return "";
        }
        List<pairs> list = map.get(key);


        int left  = 0;
        int right = list.size()-1;
        int ans = -1;

        while(left<=right)
        {
            int mid = left +(right-left)/2;

            if(list.get(mid).timestamp <=timestamp)
            {
                ans = mid;
                left = mid+1;
                
            }
            else
            {
                right = mid-1;
                
            }
        }

        if(ans == -1)
        {
            return "";
        }

        return list.get(ans).value;
        
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */