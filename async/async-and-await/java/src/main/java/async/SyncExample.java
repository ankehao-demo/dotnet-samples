package async;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.Duration;
import java.time.Instant;

/**
 * Synchronous example - fetches URLs one at a time, blocking the UI.
 * This is a Java port of the VB.NET SyncExample.
 */
public class SyncExample extends Application {
    
    private TextArea resultsTextArea;
    
    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);
        
        Button startButton = new Button("Start");
        startButton.setOnAction(e -> onStartButtonClick());
        
        resultsTextArea = new TextArea();
        resultsTextArea.setPrefRowCount(20);
        resultsTextArea.setEditable(false);
        
        root.getChildren().addAll(startButton, resultsTextArea);
        
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("Sync Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void onStartButtonClick() {
        resultsTextArea.clear();
        sumPageSizes();
        resultsTextArea.appendText("\nControl returned to onStartButtonClick.");
    }
    
    private void sumPageSizes() {
        Instant start = Instant.now();
        
        int total = 0;
        for (String url : UrlFetcher.URL_LIST) {
            try {
                int contentLength = processUrl(url);
                total += contentLength;
            } catch (Exception e) {
                displayResults(url, 0, "Error: " + e.getMessage());
            }
        }
        
        Duration elapsed = Duration.between(start, Instant.now());
        resultsTextArea.appendText(String.format("\nTotal bytes returned:  %,d", total));
        resultsTextArea.appendText(String.format("\nElapsed time:          %s\n", formatDuration(elapsed)));
    }
    
    private int processUrl(String url) throws Exception {
        byte[] content = UrlFetcher.fetchUrlSync(url);
        displayResults(url, content.length, null);
        return content.length;
    }
    
    private void displayResults(String url, int contentLength, String error) {
        if (error != null) {
            resultsTextArea.appendText(String.format("%-60s %s\n", url, error));
        } else {
            resultsTextArea.appendText(String.format("%-60s %,10d\n", url, contentLength));
        }
    }
    
    private String formatDuration(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();
        long seconds = duration.toSecondsPart();
        long millis = duration.toMillisPart();
        return String.format("%02d:%02d:%02d.%03d", hours, minutes, seconds, millis);
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
