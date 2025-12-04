package sudoku.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import sudoku.core.Game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * JavaFX Sudoku application.
 * This is a Java port of the VB.NET Windows Forms Sudoku game.
 */
public class SudokuApp extends Application {
    
    private final Game game = new Game();
    private final Random random = new Random();
    private final TextField[][] cells = new TextField[9][9];
    private final boolean[][] isClue = new boolean[9][9];
    private ComboBox<String> difficultyCombo;
    
    @Override
    public void start(Stage primaryStage) {
        game.setShowCluesListener(this::showClues);
        game.setShowSolutionListener(this::showSolution);
        
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.CENTER);
        
        HBox topBar = new HBox(10);
        topBar.setAlignment(Pos.CENTER);
        Label cluesLabel = new Label("Clues:");
        difficultyCombo = new ComboBox<>();
        difficultyCombo.getItems().addAll("Most", "Medium", "Least");
        difficultyCombo.setValue("Most");
        difficultyCombo.setOnAction(e -> game.newGame(random));
        topBar.getChildren().addAll(cluesLabel, difficultyCombo);
        
        GridPane gridPane = createSudokuGrid();
        
        HBox buttonBar = new HBox(10);
        buttonBar.setAlignment(Pos.CENTER);
        Button solutionBtn = new Button("Solution");
        solutionBtn.setOnAction(e -> game.showGridSolution());
        Button newBtn = new Button("New");
        newBtn.setOnAction(e -> game.newGame(random));
        buttonBar.getChildren().addAll(solutionBtn, newBtn);
        
        root.getChildren().addAll(topBar, gridPane, buttonBar);
        
        Scene scene = new Scene(root, 300, 380);
        primaryStage.setTitle("Sudoku");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        
        game.newGame(random);
    }
    
    private GridPane createSudokuGrid() {
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(1);
        gridPane.setVgap(1);
        gridPane.setStyle("-fx-background-color: black; -fx-padding: 2;");
        
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                TextField cell = new TextField();
                cell.setPrefSize(28, 28);
                cell.setFont(Font.font(14));
                cell.setAlignment(Pos.CENTER);
                
                String style = "-fx-background-color: white;";
                if ((row / 3 + col / 3) % 2 == 0) {
                    style = "-fx-background-color: #f0f0f0;";
                }
                cell.setStyle(style);
                
                cells[row][col] = cell;
                gridPane.add(cell, col, row);
            }
        }
        
        return gridPane;
    }
    
    private void showClues(int[][] grid) {
        int difficultyIndex = difficultyCombo.getSelectionModel().getSelectedIndex();
        int cluesToRemove = 9 - (5 - difficultyIndex);
        
        for (int y = 0; y < 9; y++) {
            List<Integer> cellIndices = new ArrayList<>();
            for (int i = 1; i <= 9; i++) {
                cellIndices.add(i);
            }
            
            for (int c = 1; c <= cluesToRemove; c++) {
                if (!cellIndices.isEmpty()) {
                    int randomIndex = random.nextInt(cellIndices.size());
                    cellIndices.remove(randomIndex);
                }
            }
            
            for (int x = 0; x < 9; x++) {
                TextField cell = cells[y][x];
                if (cellIndices.contains(x + 1)) {
                    cell.setText(String.valueOf(grid[y][x]));
                    cell.setStyle(cell.getStyle() + " -fx-text-fill: red;");
                    cell.setEditable(false);
                    isClue[y][x] = true;
                } else {
                    cell.setText("");
                    cell.setStyle(cell.getStyle().replace(" -fx-text-fill: red;", "").replace(" -fx-text-fill: blue;", "") + " -fx-text-fill: black;");
                    cell.setEditable(true);
                    isClue[y][x] = false;
                }
            }
        }
    }
    
    private void showSolution(int[][] grid) {
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                TextField cell = cells[y][x];
                if (!isClue[y][x]) {
                    String currentValue = cell.getText();
                    String correctValue = String.valueOf(grid[y][x]);
                    
                    if (currentValue.isEmpty() || !currentValue.equals(correctValue)) {
                        cell.setText(correctValue);
                        cell.setStyle(cell.getStyle().replace(" -fx-text-fill: black;", "") + " -fx-text-fill: blue;");
                    }
                }
            }
        }
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
