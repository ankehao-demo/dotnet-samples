package encoding;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for the Cyrillic to Latin transliteration.
 */
class CyrillicToLatinTest {
    
    @Test
    void testUppercaseCyrillic() {
        assertEquals("A", CyrillicToLatinFallback.transliterate("\u0410"));
        assertEquals("B", CyrillicToLatinFallback.transliterate("\u0411"));
        assertEquals("V", CyrillicToLatinFallback.transliterate("\u0412"));
        assertEquals("G", CyrillicToLatinFallback.transliterate("\u0413"));
        assertEquals("D", CyrillicToLatinFallback.transliterate("\u0414"));
        assertEquals("E", CyrillicToLatinFallback.transliterate("\u0415"));
        assertEquals("Zh", CyrillicToLatinFallback.transliterate("\u0416"));
        assertEquals("Z", CyrillicToLatinFallback.transliterate("\u0417"));
    }
    
    @Test
    void testLowercaseCyrillic() {
        assertEquals("a", CyrillicToLatinFallback.transliterate("\u0430"));
        assertEquals("b", CyrillicToLatinFallback.transliterate("\u0431"));
        assertEquals("v", CyrillicToLatinFallback.transliterate("\u0432"));
        assertEquals("g", CyrillicToLatinFallback.transliterate("\u0433"));
        assertEquals("d", CyrillicToLatinFallback.transliterate("\u0434"));
        assertEquals("e", CyrillicToLatinFallback.transliterate("\u0435"));
        assertEquals("zh", CyrillicToLatinFallback.transliterate("\u0436"));
        assertEquals("z", CyrillicToLatinFallback.transliterate("\u0437"));
    }
    
    @Test
    void testMultiCharacterTransliteration() {
        assertEquals("Shch", CyrillicToLatinFallback.transliterate("\u0429"));
        assertEquals("shch", CyrillicToLatinFallback.transliterate("\u0449"));
        assertEquals("Kh", CyrillicToLatinFallback.transliterate("\u0425"));
        assertEquals("kh", CyrillicToLatinFallback.transliterate("\u0445"));
        assertEquals("Ts", CyrillicToLatinFallback.transliterate("\u0426"));
        assertEquals("ts", CyrillicToLatinFallback.transliterate("\u0446"));
    }
    
    @Test
    void testMixedText() {
        String input = "Hello \u041F\u0440\u0438\u0432\u0435\u0442 World";
        String expected = "Hello Privet World";
        assertEquals(expected, CyrillicToLatinFallback.transliterate(input));
    }
    
    @Test
    void testFullCyrillicWord() {
        // "Москва" (Moscow)
        String input = "\u041C\u043E\u0441\u043A\u0432\u0430";
        String expected = "Moskva";
        assertEquals(expected, CyrillicToLatinFallback.transliterate(input));
    }
    
    @Test
    void testEmptyString() {
        assertEquals("", CyrillicToLatinFallback.transliterate(""));
    }
    
    @Test
    void testNullString() {
        assertNull(CyrillicToLatinFallback.transliterate(null));
    }
    
    @Test
    void testAsciiOnly() {
        String input = "Hello World 123";
        assertEquals(input, CyrillicToLatinFallback.transliterate(input));
    }
    
    @Test
    void testSpecialCyrillicCharacters() {
        assertEquals("'", CyrillicToLatinFallback.transliterate("\u042A")); // Hard sign
        assertEquals("'", CyrillicToLatinFallback.transliterate("\u042C")); // Soft sign
        assertEquals("Ye", CyrillicToLatinFallback.transliterate("\u042B"));
        assertEquals("yi", CyrillicToLatinFallback.transliterate("\u044B"));
    }
}
