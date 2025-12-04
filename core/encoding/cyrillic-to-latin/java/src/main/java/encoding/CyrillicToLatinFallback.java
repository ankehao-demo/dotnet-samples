package encoding;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.HashMap;
import java.util.Map;

/**
 * Custom CharsetEncoder that transliterates Cyrillic characters to Latin equivalents.
 * This is a Java port of the VB.NET CyrillicToLatinFallback class.
 */
public class CyrillicToLatinFallback extends CharsetEncoder {
    
    private final Map<Character, String> table;
    private String pendingOutput = "";
    private int pendingIndex = 0;
    
    public CyrillicToLatinFallback(Charset cs) {
        super(cs, 1.0f, 4.0f);
        this.table = new HashMap<>();
        initializeTable();
    }
    
    private void initializeTable() {
        // Uppercase modern Cyrillic characters
        table.put('\u0410', "A");
        table.put('\u0411', "B");
        table.put('\u0412', "V");
        table.put('\u0413', "G");
        table.put('\u0414', "D");
        table.put('\u0415', "E");
        table.put('\u0416', "Zh");
        table.put('\u0417', "Z");
        table.put('\u0418', "I");
        table.put('\u0419', "I");
        table.put('\u041A', "K");
        table.put('\u041B', "L");
        table.put('\u041C', "M");
        table.put('\u041D', "N");
        table.put('\u041E', "O");
        table.put('\u041F', "P");
        table.put('\u0420', "R");
        table.put('\u0421', "S");
        table.put('\u0422', "T");
        table.put('\u0423', "U");
        table.put('\u0424', "F");
        table.put('\u0425', "Kh");
        table.put('\u0426', "Ts");
        table.put('\u0427', "Ch");
        table.put('\u0428', "Sh");
        table.put('\u0429', "Shch");
        table.put('\u042A', "'");    // Hard sign
        table.put('\u042B', "Ye");
        table.put('\u042C', "'");    // Soft sign
        table.put('\u042D', "E");
        table.put('\u042E', "Iu");
        table.put('\u042F', "Ia");
        
        // Lowercase modern Cyrillic characters
        table.put('\u0430', "a");
        table.put('\u0431', "b");
        table.put('\u0432', "v");
        table.put('\u0433', "g");
        table.put('\u0434', "d");
        table.put('\u0435', "e");
        table.put('\u0436', "zh");
        table.put('\u0437', "z");
        table.put('\u0438', "i");
        table.put('\u0439', "i");
        table.put('\u043A', "k");
        table.put('\u043B', "l");
        table.put('\u043C', "m");
        table.put('\u043D', "n");
        table.put('\u043E', "o");
        table.put('\u043F', "p");
        table.put('\u0440', "r");
        table.put('\u0441', "s");
        table.put('\u0442', "t");
        table.put('\u0443', "u");
        table.put('\u0444', "f");
        table.put('\u0445', "kh");
        table.put('\u0446', "ts");
        table.put('\u0447', "ch");
        table.put('\u0448', "sh");
        table.put('\u0449', "shch");
        table.put('\u044A', "'");   // Hard sign
        table.put('\u044B', "yi");
        table.put('\u044C', "'");   // Soft sign
        table.put('\u044D', "e");
        table.put('\u044E', "iu");
        table.put('\u044F', "ia");
    }
    
    @Override
    protected CoderResult encodeLoop(CharBuffer in, ByteBuffer out) {
        while (in.hasRemaining()) {
            // First, output any pending characters from previous transliteration
            while (pendingIndex < pendingOutput.length()) {
                if (!out.hasRemaining()) {
                    return CoderResult.OVERFLOW;
                }
                out.put((byte) pendingOutput.charAt(pendingIndex++));
            }
            pendingOutput = "";
            pendingIndex = 0;
            
            char c = in.get();
            
            // Check if this is a Cyrillic character that needs transliteration
            if (c >= '\u0410' && c <= '\u044F') {
                String replacement = table.get(c);
                if (replacement != null) {
                    pendingOutput = replacement;
                    pendingIndex = 0;
                } else {
                    // Unknown Cyrillic character, skip it
                    continue;
                }
            } else if (c <= 0x7F) {
                // ASCII character, output directly
                if (!out.hasRemaining()) {
                    in.position(in.position() - 1);
                    return CoderResult.OVERFLOW;
                }
                out.put((byte) c);
            } else {
                // Non-ASCII, non-Cyrillic character - skip or replace with ?
                if (!out.hasRemaining()) {
                    in.position(in.position() - 1);
                    return CoderResult.OVERFLOW;
                }
                out.put((byte) '?');
            }
        }
        
        // Output any remaining pending characters
        while (pendingIndex < pendingOutput.length()) {
            if (!out.hasRemaining()) {
                return CoderResult.OVERFLOW;
            }
            out.put((byte) pendingOutput.charAt(pendingIndex++));
        }
        pendingOutput = "";
        pendingIndex = 0;
        
        return CoderResult.UNDERFLOW;
    }
    
    @Override
    protected void implReset() {
        pendingOutput = "";
        pendingIndex = 0;
    }
    
    /**
     * Gets the maximum number of bytes that can be produced for a single character.
     * The maximum is 4 for "Shch" and "shch".
     */
    public int getMaxCharCount() {
        return 4;
    }
    
    /**
     * Transliterates a string from Cyrillic to Latin.
     * This is a convenience method for simple string conversion.
     */
    public static String transliterate(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        
        Map<Character, String> table = new HashMap<>();
        // Uppercase
        table.put('\u0410', "A");
        table.put('\u0411', "B");
        table.put('\u0412', "V");
        table.put('\u0413', "G");
        table.put('\u0414', "D");
        table.put('\u0415', "E");
        table.put('\u0416', "Zh");
        table.put('\u0417', "Z");
        table.put('\u0418', "I");
        table.put('\u0419', "I");
        table.put('\u041A', "K");
        table.put('\u041B', "L");
        table.put('\u041C', "M");
        table.put('\u041D', "N");
        table.put('\u041E', "O");
        table.put('\u041F', "P");
        table.put('\u0420', "R");
        table.put('\u0421', "S");
        table.put('\u0422', "T");
        table.put('\u0423', "U");
        table.put('\u0424', "F");
        table.put('\u0425', "Kh");
        table.put('\u0426', "Ts");
        table.put('\u0427', "Ch");
        table.put('\u0428', "Sh");
        table.put('\u0429', "Shch");
        table.put('\u042A', "'");
        table.put('\u042B', "Ye");
        table.put('\u042C', "'");
        table.put('\u042D', "E");
        table.put('\u042E', "Iu");
        table.put('\u042F', "Ia");
        // Lowercase
        table.put('\u0430', "a");
        table.put('\u0431', "b");
        table.put('\u0432', "v");
        table.put('\u0433', "g");
        table.put('\u0434', "d");
        table.put('\u0435', "e");
        table.put('\u0436', "zh");
        table.put('\u0437', "z");
        table.put('\u0438', "i");
        table.put('\u0439', "i");
        table.put('\u043A', "k");
        table.put('\u043B', "l");
        table.put('\u043C', "m");
        table.put('\u043D', "n");
        table.put('\u043E', "o");
        table.put('\u043F', "p");
        table.put('\u0440', "r");
        table.put('\u0441', "s");
        table.put('\u0442', "t");
        table.put('\u0443', "u");
        table.put('\u0444', "f");
        table.put('\u0445', "kh");
        table.put('\u0446', "ts");
        table.put('\u0447', "ch");
        table.put('\u0448', "sh");
        table.put('\u0449', "shch");
        table.put('\u044A', "'");
        table.put('\u044B', "yi");
        table.put('\u044C', "'");
        table.put('\u044D', "e");
        table.put('\u044E', "iu");
        table.put('\u044F', "ia");
        
        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            String replacement = table.get(c);
            if (replacement != null) {
                result.append(replacement);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
