package async;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;

/**
 * Serial async example - fetches URLs one at a time asynchronously.
 * This is a Java port of the VB.NET SerialAsyncExample.
 */
public class SerialAsyncApp extends Application {
    
    private TextArea resultsTextArea;
    private Button startButton;
    
    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);
        
        startButton = new Button("Start");
        startButton.setOnAction(e -> onStartButtonClick());
        
        resultsTextArea = new TextArea();
        resultsTextArea.setPrefRowCount(20);
        resultsTextArea.setEditable(false);
        
        root.getChildren().addAll(startButton, resultsTextArea);
        
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("Serial Async Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void onStartButtonClick() {
        startButton.setDisable(true);
        resultsTextArea.clear();
        
        sumPageSizesAsync().thenRun(() -> 
            Platform.runLater(() -> {
                resultsTextArea.appendText("\nControl returned to onStartButtonClick.");
                startButton.setDisable(true);
            })
        );
    }
    
    private CompletableFuture<Void> sumPageSizesAsync() {
        Instant start = Instant.now();
        
        CompletableFuture<Integer> totalFuture = CompletableFuture.completedFuture(0);
        
        for (String url : UrlFetcher.URL_LIST) {
            totalFuture = totalFuture.thenCompose(total -> 
                processUrlAsync(url).thenApply(contentLength -> total + contentLength)
            );
        }
        
        return totalFuture.thenAccept(total -> {
            Duration elapsed = Duration.between(start, Instant.now());
            Platform.runLater(() -> {
                resultsTextArea.appendText(String.format("\nTotal bytes returned:  %,d", total));
                resultsTextArea.appendText(String.format("\nElapsed time:          %s\n", formatDuration(elapsed)));
            });
        });
    }
    
    private CompletableFuture<Integer> processUrlAsync(String url) {
        return UrlFetcher.fetchUrlAsync(url)
                .thenApply(content -> {
                    Platform.runLater(() -> displayResults(url, content.length));
                    return content.length;
                })
                .exceptionally(e -> {
                    Platform.runLater(() -> displayResults(url, 0));
                    return 0;
                });
    }
    
    private void displayResults(String url, int contentLength) {
        resultsTextArea.appendText(String.format("%-60s %,10d\n", url, contentLength));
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
