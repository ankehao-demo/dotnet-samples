package orleans;

import java.util.concurrent.CompletableFuture;

/**
 * Orleans grain implementation class.
 * This is a Java port of the VB.NET HelloGrain class.
 * 
 * In Orleans, grains are virtual actors that maintain state and process messages.
 * This Java version simulates the grain behavior using CompletableFuture.
 */
public class HelloGrain implements IHelloGrain {
    
    private final long key;
    
    public HelloGrain(long key) {
        this.key = key;
    }
    
    @Override
    public CompletableFuture<String> sayHello(String greeting) {
        return CompletableFuture.completedFuture("Hello, this is Java speaking!");
    }
    
    @Override
    public long getKey() {
        return key;
    }
}
