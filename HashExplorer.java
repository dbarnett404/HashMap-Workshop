public class HashExplorer {
    
    /**
     * Simple division method hash function
     */
    public static int simpleHash(String key, int tableSize) {
        // Convert string to integer and apply modulo
        // Hint: Use key.hashCode() to get integer representation
        // YOUR CODE HERE
        return -1; // placeholder        
    }
    
    /**`
     * Improved hash using MAD method
     */
    public static int madHash(String key, int tableSize) {
        int a = 7;  // multiplier
        int b = 3;  // additive constant  
        int p = 101; // prime number > tableSize
        
        // Apply MAD formula: ((a*hashCode + b) % p) % tableSize
        // YOUR CODE HERE
         return -1; // placeholder   
    }
    
    /**
     * Test hash functions with sample data
     */
    public static void main(String[] args) {
        String[] testKeys = {"alice", "bob", "charlie", "david", "emma", 
                           "frank", "grace", "henry", "iris", "jack"};
        int tableSize = 7;
        
        System.out.println("Key\t\tSimple Hash\tMAD Hash");
        System.out.println("---\t\t-----------\t--------");
        
        for (String key : testKeys) {
            int simple = simpleHash(key, tableSize);
            int mad = madHash(key, tableSize);
            System.out.printf("%-10s\t%d\t\t%d%n", key, simple, mad);
        }
        
        // Count collisions for each method
        countCollisions(testKeys, tableSize);
    }
    
    /**
     * Count and display collision statistics
     */
    public static void countCollisions(String[] keys, int tableSize) {
        // YOUR CODE HERE - implement collision counting
        // Create arrays to track which buckets are used
        // Count how many keys map to each bucket
        // Display results
    }
}
