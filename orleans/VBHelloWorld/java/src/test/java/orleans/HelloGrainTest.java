package orleans;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.concurrent.ExecutionException;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for the Orleans Hello World grain.
 */
class HelloGrainTest {
    
    @BeforeEach
    void setUp() {
        GrainFactory.clear();
    }
    
    @Test
    void testSayHello() throws ExecutionException, InterruptedException {
        IHelloGrain grain = new HelloGrain(0);
        String response = grain.sayHello("Hello!").get();
        assertEquals("Hello, this is Java speaking!", response);
    }
    
    @Test
    void testGrainKey() {
        IHelloGrain grain = new HelloGrain(42);
        assertEquals(42, grain.getKey());
    }
    
    @Test
    void testGrainFactoryCreatesGrain() {
        IHelloGrain grain = GrainFactory.getGrain(0);
        assertNotNull(grain);
        assertEquals(0, grain.getKey());
    }
    
    @Test
    void testGrainFactoryReturnsSameInstance() {
        IHelloGrain grain1 = GrainFactory.getGrain(0);
        IHelloGrain grain2 = GrainFactory.getGrain(0);
        assertSame(grain1, grain2);
    }
    
    @Test
    void testGrainFactoryCreatesDifferentInstances() {
        IHelloGrain grain1 = GrainFactory.getGrain(0);
        IHelloGrain grain2 = GrainFactory.getGrain(1);
        assertNotSame(grain1, grain2);
        assertEquals(0, grain1.getKey());
        assertEquals(1, grain2.getKey());
    }
    
    @Test
    void testActiveGrainCount() {
        assertEquals(0, GrainFactory.getActiveGrainCount());
        GrainFactory.getGrain(0);
        assertEquals(1, GrainFactory.getActiveGrainCount());
        GrainFactory.getGrain(1);
        assertEquals(2, GrainFactory.getActiveGrainCount());
        GrainFactory.getGrain(0); // Same key, no new grain
        assertEquals(2, GrainFactory.getActiveGrainCount());
    }
    
    @Test
    void testClearGrains() {
        GrainFactory.getGrain(0);
        GrainFactory.getGrain(1);
        assertEquals(2, GrainFactory.getActiveGrainCount());
        GrainFactory.clear();
        assertEquals(0, GrainFactory.getActiveGrainCount());
    }
}
