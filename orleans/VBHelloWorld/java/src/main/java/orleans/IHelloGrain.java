package orleans;

import java.util.concurrent.CompletableFuture;

/**
 * Orleans grain communication interface.
 * This is a Java port of the VB.NET IHelloGrain interface.
 * 
 * In Orleans, grains are virtual actors that can be activated on demand.
 * This Java version uses CompletableFuture to simulate the async nature of Orleans.
 */
public interface IHelloGrain {
    
    /**
     * Says hello with the given greeting.
     * 
     * @param greeting The greeting message
     * @return A CompletableFuture containing the response
     */
    CompletableFuture<String> sayHello(String greeting);
    
    /**
     * Gets the grain's unique key.
     * In Orleans, grains are identified by a key (integer, string, or GUID).
     * 
     * @return The grain's integer key
     */
    long getKey();
}
