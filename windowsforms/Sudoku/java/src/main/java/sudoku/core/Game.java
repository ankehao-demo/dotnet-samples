package sudoku.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

/**
 * Core Sudoku game logic.
 * This is a Java port of the VB.NET Game class.
 */
public class Game {
    
    private final List<Integer>[] hRow = new ArrayList[9];
    private final List<Integer>[] vRow = new ArrayList[9];
    private final List<Integer>[] threeSquare = new ArrayList[9];
    private final int[][] grid = new int[9][9];
    
    private Random random;
    
    private Consumer<int[][]> showCluesListener;
    private Consumer<int[][]> showSolutionListener;
    
    public Game() {
        for (int i = 0; i < 9; i++) {
            hRow[i] = new ArrayList<>();
            vRow[i] = new ArrayList<>();
            threeSquare[i] = new ArrayList<>();
        }
    }
    
    public void setShowCluesListener(Consumer<int[][]> listener) {
        this.showCluesListener = listener;
    }
    
    public void setShowSolutionListener(Consumer<int[][]> listener) {
        this.showSolutionListener = listener;
    }
    
    public void newGame(Random rn) {
        this.random = rn;
        createNewGame();
    }
    
    private void initializeLists() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        for (int x = 0; x < 9; x++) {
            hRow[x] = new ArrayList<>(numbers);
            vRow[x] = new ArrayList<>(numbers);
            threeSquare[x] = new ArrayList<>(numbers);
            Arrays.fill(grid[x], 0);
        }
    }
    
    private void createNewGame() {
        boolean complete = false;
        
        while (!complete) {
            initializeLists();
            
            outer:
            for (int y = 0; y < 9; y++) {
                for (int x = 0; x < 9; x++) {
                    grid[y][x] = 0;
                    int si = (y / 3) * 3 + (x / 3);
                    
                    List<Integer> useful = new ArrayList<>(hRow[y]);
                    useful.retainAll(vRow[x]);
                    useful.retainAll(threeSquare[si]);
                    
                    if (!useful.isEmpty()) {
                        int randomNumber = useful.get(random.nextInt(useful.size()));
                        hRow[y].remove(Integer.valueOf(randomNumber));
                        vRow[x].remove(Integer.valueOf(randomNumber));
                        threeSquare[si].remove(Integer.valueOf(randomNumber));
                        grid[y][x] = randomNumber;
                        
                        if (y == 8 && x == 8) {
                            complete = true;
                            break outer;
                        }
                    } else {
                        break outer;
                    }
                }
            }
        }
        
        if (showCluesListener != null) {
            showCluesListener.accept(grid);
        }
    }
    
    public void showGridSolution() {
        if (showSolutionListener != null) {
            showSolutionListener.accept(grid);
        }
    }
    
    public int[][] getGrid() {
        int[][] copy = new int[9][9];
        for (int i = 0; i < 9; i++) {
            copy[i] = Arrays.copyOf(grid[i], 9);
        }
        return copy;
    }
}
