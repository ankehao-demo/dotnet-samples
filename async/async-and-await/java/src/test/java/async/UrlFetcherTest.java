package async;

import org.junit.jupiter.api.Test;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for the URL fetcher utility.
 */
class UrlFetcherTest {
    
    @Test
    void testUrlListNotEmpty() {
        assertFalse(UrlFetcher.URL_LIST.isEmpty());
        assertEquals(6, UrlFetcher.URL_LIST.size());
    }
    
    @Test
    void testExtendedUrlListNotEmpty() {
        assertFalse(UrlFetcher.EXTENDED_URL_LIST.isEmpty());
        assertEquals(19, UrlFetcher.EXTENDED_URL_LIST.size());
    }
    
    @Test
    void testGetContentLengthWithNull() {
        assertEquals(0, UrlFetcher.getContentLength(null));
    }
    
    @Test
    void testGetContentLengthWithEmptyArray() {
        assertEquals(0, UrlFetcher.getContentLength(new byte[0]));
    }
    
    @Test
    void testGetContentLengthWithData() {
        byte[] data = new byte[100];
        assertEquals(100, UrlFetcher.getContentLength(data));
    }
    
    @Test
    void testFetchUrlAsyncReturnsCompletableFuture() {
        CompletableFuture<byte[]> future = UrlFetcher.fetchUrlAsync("https://example.com");
        assertNotNull(future);
    }
    
    @Test
    void testUrlListContainsExpectedUrls() {
        assertTrue(UrlFetcher.URL_LIST.contains("https://docs.microsoft.com"));
        assertTrue(UrlFetcher.URL_LIST.contains("https://docs.microsoft.com/dotnet"));
    }
    
    @Test
    void testExtendedUrlListContainsExpectedUrls() {
        assertTrue(UrlFetcher.EXTENDED_URL_LIST.contains("https://docs.microsoft.com"));
        assertTrue(UrlFetcher.EXTENDED_URL_LIST.contains("https://docs.microsoft.com/visualstudio"));
        assertTrue(UrlFetcher.EXTENDED_URL_LIST.contains("https://docs.microsoft.com/gaming"));
    }
    
    @Test
    void testFetchUrlAsyncWithInvalidUrl() {
        CompletableFuture<byte[]> future = UrlFetcher.fetchUrlAsync("https://invalid-url-that-does-not-exist-12345.com");
        
        assertThrows(Exception.class, () -> {
            try {
                future.get(5, TimeUnit.SECONDS);
            } catch (ExecutionException e) {
                throw e.getCause();
            }
        });
    }
}
