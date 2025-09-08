public class HashMapLinearProbing implements Map {
    private MapNode[] table;
    private int size;
    private int capacity;
    private final MapNode DELETED = new MapNode("DELETED", null); // Tombstone
    
    public HashMapLinearProbing(int initialCapacity) {
        this.capacity = initialCapacity;
        this.table = new MapNode[capacity];
        this.size = 0;
    }
    
    private int hash(String key) {
        return Math.abs(key.hashCode()) % capacity;
    }
    
    @Override
    public Object put(String key, Object data) {
        if (size >= capacity * 0.75) { // Check load factor
            System.out.println("Warning: High load factor!");
        }
        
        int index = hash(key);
        int originalIndex = index;
        
        // YOUR CODE HERE
        // Implement linear probing:
        // 1. Start at hash(key)
        // 2. If empty or DELETED, insert here
        // 3. If same key, update value
        // 4. Otherwise, move to next index (circular)
        // 5. Handle full table case
        
        return null; // Placeholder
    }
    
    @Override
    public Object get(String key) {
        // YOUR CODE HERE
        // Similar probing logic for retrieval
        return null; // Placeholder
    }
    
    @Override
    public Object remove(String key) {
        // YOUR CODE HERE  
        // Find key and mark as DELETED (tombstone)
        return null; // Placeholder
    }
    
    // Implement remaining methods...
    @Override
    public boolean containsKey(String key) { return get(key) != null; }
    @Override
    public int size() { return size; }
    @Override
    public void print() { /* Implementation similar to chaining version */ }
}
