import java.util.LinkedList;

public class HashMapChaining implements Map {
    private LinkedList<MapNode>[] buckets;
    private int size;
    private int capacity;
    
    @SuppressWarnings("unchecked")
    public HashMapChaining(int initialCapacity) {
        this.capacity = initialCapacity;
        this.buckets = new LinkedList[capacity];
        this.size = 0;
        
        // Initialize each bucket with an empty LinkedList
        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }
    }
    
    /**
     * Hash function - use simple division method
     */
    private int hash(String key) {
        return Math.abs(key.hashCode()) % capacity;
    }
    
    @Override
    public Object put(String key, Object data) {
        // YOUR CODE HERE
        // 1. Get bucket index using hash function
        // 2. Search the chain for existing key
        // 3. If found, update value and return old value
        // 4. If not found, add new node and increment size
        // 5. Return null for new entries
        return null; // placeholder
    }
    
    @Override
    public Object get(String key) {
        // YOUR CODE HERE
        // 1. Get bucket index using hash function
        // 2. Search through the chain at that bucket
        // 3. Return value if key found, null otherwise
        return null; // placeholder
    }
    
    @Override
    public boolean containsKey(String key) {
        // YOUR CODE HERE
        // Use get() method or implement similar logic
        return false; // placeholder
    }
    
    @Override
    public Object remove(String key) {
        // YOUR CODE HERE
        // 1. Get bucket index using hash function
        // 2. Search through the chain
        // 3. If found, remove node and decrement size
        // 4. Return removed value, or null if not found
        return null; // placeholder
    }
    
    @Override
    public int size() {
        return size;
    }
    
    @Override
    public void print() {
        System.out.println("\n=== HashMap Contents ===");
        for (int i = 0; i < capacity; i++) {
            if (!buckets[i].isEmpty()) {
                System.out.print("Bucket " + i + ": ");
                for (MapNode node : buckets[i]) {
                    System.out.print("[" + node.getKey() + ":" + node.getData() + "] ");
                }
                System.out.println();
            }
        }
        System.out.println("Total entries: " + size);
        System.out.println("Load factor: " + String.format("%.2f", (double)size/capacity));
    }
    
    /**
     * Display collision statistics
     */
    public void printCollisionStats() {
        int emptyBuckets = 0;
        int maxChainLength = 0;
        int totalCollisions = 0;
        
        // YOUR CODE HERE
        // Calculate and display:
        // - Number of empty buckets
        // - Maximum chain length
        // - Total number of collisions
        // - Average chain length for non-empty buckets
    }
}
