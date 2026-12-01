class LRUCache {
    class Node
    {
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key,int val)
        {
            this.key = key;
            this.val = val;
        }
    }

    HashMap<Integer,Node> map;
    Node left;
    Node right;

    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;

        map = new HashMap<>();

        left = new Node(0,0);
        right = new Node(0,0);

        left.next = right;
        right.prev = left;
        
    }
    

    private void remove(Node node)
    {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insert(Node node)
    {
        Node prev = right.prev;

        prev.next = node;
        node.prev = prev;

        node.next = right;
        right.prev = node;
    }

    
    public int get(int key) {
        if(!map.containsKey(key))
        {
            return -1;
        }

        Node node = map.get(key);
        remove(node);
        insert(node);

        return node.val;
        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key))
        {
            remove(map.get(key)); 
        }

        Node node = new Node(key,value);
        map.put(key,node);

        insert(node);

        if(map.size()>capacity)
        {
            Node lru = left.next;
            remove(lru);

            map.remove(lru.key);
        }
        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */