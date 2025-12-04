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
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Parallel async example - fetches all URLs concurrently.
 * This is a Java port of the VB.NET ParallelAsyncExample.
 */
public class ParallelAsyncApp extends Application {
    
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
        resultsTextArea.setPrefRowCount(25);
        resultsTextArea.setEditable(false);
        
        root.getChildren().addAll(startButton, resultsTextArea);
        
        Scene scene = new Scene(root, 600, 500);
        primaryStage.setTitle("Parallel Async Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void onStartButtonClick() {
        startButton.setDisable(true);
        resultsTextArea.clear();
        
        CompletableFuture.runAsync(this::startSumPageSizesAsync);
    }
    
    private void startSumPageSizesAsync() {
        sumPageSizesAsync().thenRun(() -> 
            Platform.runLater(() -> {
                resultsTextArea.appendText("\nControl returned to onStartButtonClick.");
                startButton.setDisable(false);
            })
        );
    }
    
    private CompletableFuture<Void> sumPageSizesAsync() {
        Instant start = Instant.now();
        
        List<CompletableFuture<Integer>> downloadTasks = UrlFetcher.EXTENDED_URL_LIST.stream()
                .map(this::processUrlAsync)
                .collect(Collectors.toList());
        
        CompletableFuture<Void> allTasks = CompletableFuture.allOf(
                downloadTasks.toArray(new CompletableFuture[0])
        );
        
        return allTasks.thenRun(() -> {
            int total = downloadTasks.stream()
                    .mapToInt(future -> future.join())
                    .sum();
            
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
                    displayResultsAsync(url, content.length);
                    return content.length;
                })
                .exceptionally(e -> {
                    displayResultsAsync(url, 0);
                    return 0;
                });
    }
    
    private void displayResultsAsync(String url, int contentLength) {
        Platform.runLater(() -> 
            resultsTextArea.appendText(String.format("%-60s %,10d\n", url, contentLength))
        );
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
