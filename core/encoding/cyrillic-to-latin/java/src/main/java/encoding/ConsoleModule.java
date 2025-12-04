package encoding;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Main entry point for the Cyrillic to Latin transliteration application.
 * This is a Java port of the VB.NET ConsoleModule.
 */
public class ConsoleModule {
    
    public static void main(String[] args) {
        // Get command line arguments
        if (args.length != 2 || args[0] == null || args[0].isBlank() || args[1] == null || args[1].isBlank()) {
            System.out.println("There must be a source and a destination file.");
            showSyntax();
            return;
        }
        
        String source = args[0];
        String destination = args[1];
        
        File sourceFile = new File(source);
        if (!sourceFile.exists()) {
            System.out.println("The source file \n   '" + source + "'\ncannot be found.");
            showSyntax();
            return;
        }
        
        try {
            // Check whether destination file exists and exit if it should not be overwritten
            File destFile = new File(destination);
            if (destFile.exists()) {
                System.out.print("The destination file \n   '" + destination + "'\nexists. Overwrite it? (Y/N) ");
                Scanner scanner = new Scanner(System.in);
                String response = scanner.nextLine();
                if (response.isEmpty() || Character.toUpperCase(response.charAt(0)) == 'N') {
                    return;
                }
            }
            
            // Read source file and transliterate
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(sourceFile), StandardCharsets.UTF_8));
                 BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(destFile), StandardCharsets.UTF_8))) {
                
                char[] buffer = new char[100];
                int charsRead;
                
                while ((charsRead = reader.read(buffer, 0, buffer.length)) != -1) {
                    String chunk = new String(buffer, 0, charsRead);
                    String transliterated = CyrillicToLatinFallback.transliterate(chunk);
                    writer.write(transliterated);
                }
            }
            
            System.out.println("Transliteration complete. Output written to: " + destination);
            
        } catch (IOException e) {
            if (e.getMessage().contains("directory")) {
                System.out.println("Invalid directory: " + e.getMessage());
            } else {
                System.out.println("I/O exception: " + e.getMessage());
            }
        }
    }
    
    private static void showSyntax() {
        System.out.println();
        System.out.println("Syntax: CyrillicToLatin <source> <destination>");
        System.out.println("   where <source>      = source filename");
        System.out.println("         <destination> = destination filename");
        System.out.println();
    }
}
