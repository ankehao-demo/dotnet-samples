package orleans;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Simple grain factory that simulates Orleans grain activation.
 * In Orleans, grains are activated on demand and can be accessed by their key.
 * This Java version provides a simple factory pattern for grain creation.
 */
public class GrainFactory {
    
    private static final Map<Long, IHelloGrain> grains = new ConcurrentHashMap<>();
    
    /**
     * Gets or creates a grain with the specified key.
     * This simulates Orleans' virtual actor model where grains are activated on demand.
     * 
     * @param key The grain's unique key
     * @return The grain instance
     */
    public static IHelloGrain getGrain(long key) {
        return grains.computeIfAbsent(key, HelloGrain::new);
    }
    
    /**
     * Clears all grain instances.
     * This is useful for testing purposes.
     */
    public static void clear() {
        grains.clear();
    }
    
    /**
     * Gets the number of active grains.
     * 
     * @return The count of active grains
     */
    public static int getActiveGrainCount() {
        return grains.size();
    }
}
