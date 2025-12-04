package orleans;

import java.util.concurrent.ExecutionException;

/**
 * Main entry point for the Orleans Hello World application.
 * This demonstrates the basic usage of the grain pattern in Java.
 */
public class Program {
    
    public static void main(String[] args) {
        System.out.println("Orleans VB Hello World - Java Port");
        System.out.println("===================================");
        
        try {
            // Get a grain with key 0
            IHelloGrain grain = GrainFactory.getGrain(0);
            
            // Call the grain's sayHello method
            String response = grain.sayHello("Hello from client!").get();
            
            System.out.println("Grain response: " + response);
            System.out.println("Grain key: " + grain.getKey());
            System.out.println("Active grains: " + GrainFactory.getActiveGrainCount());
            
            // Demonstrate grain reuse - same key returns same grain
            IHelloGrain sameGrain = GrainFactory.getGrain(0);
            System.out.println("Same grain instance: " + (grain == sameGrain));
            
            // Create another grain with different key
            IHelloGrain anotherGrain = GrainFactory.getGrain(1);
            System.out.println("Another grain key: " + anotherGrain.getKey());
            System.out.println("Active grains after second: " + GrainFactory.getActiveGrainCount());
            
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
        
        System.out.println("===================================");
        System.out.println("Done!");
    }
}
