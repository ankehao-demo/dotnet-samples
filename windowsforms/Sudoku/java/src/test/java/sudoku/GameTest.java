package sudoku;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sudoku.core.Game;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for the Sudoku Game logic.
 */
class GameTest {
    
    private Game game;
    
    @BeforeEach
    void setUp() {
        game = new Game();
    }
    
    @Test
    void testNewGameGeneratesValidGrid() {
        AtomicBoolean cluesShown = new AtomicBoolean(false);
        game.setShowCluesListener(grid -> cluesShown.set(true));
        
        game.newGame(new Random(42));
        
        assertTrue(cluesShown.get());
        int[][] grid = game.getGrid();
        assertNotNull(grid);
        assertEquals(9, grid.length);
        
        for (int[] row : grid) {
            assertEquals(9, row.length);
        }
    }
    
    @Test
    void testGridContainsValidNumbers() {
        game.newGame(new Random(42));
        int[][] grid = game.getGrid();
        
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                assertTrue(grid[y][x] >= 1 && grid[y][x] <= 9,
                    "Cell [" + y + "][" + x + "] contains invalid value: " + grid[y][x]);
            }
        }
    }
    
    @Test
    void testRowsContainUniqueNumbers() {
        game.newGame(new Random(42));
        int[][] grid = game.getGrid();
        
        for (int y = 0; y < 9; y++) {
            Set<Integer> rowNumbers = new HashSet<>();
            for (int x = 0; x < 9; x++) {
                assertTrue(rowNumbers.add(grid[y][x]),
                    "Row " + y + " contains duplicate number: " + grid[y][x]);
            }
            assertEquals(9, rowNumbers.size());
        }
    }
    
    @Test
    void testColumnsContainUniqueNumbers() {
        game.newGame(new Random(42));
        int[][] grid = game.getGrid();
        
        for (int x = 0; x < 9; x++) {
            Set<Integer> colNumbers = new HashSet<>();
            for (int y = 0; y < 9; y++) {
                assertTrue(colNumbers.add(grid[y][x]),
                    "Column " + x + " contains duplicate number: " + grid[y][x]);
            }
            assertEquals(9, colNumbers.size());
        }
    }
    
    @Test
    void testThreeByThreeSquaresContainUniqueNumbers() {
        game.newGame(new Random(42));
        int[][] grid = game.getGrid();
        
        for (int squareY = 0; squareY < 3; squareY++) {
            for (int squareX = 0; squareX < 3; squareX++) {
                Set<Integer> squareNumbers = new HashSet<>();
                for (int y = squareY * 3; y < squareY * 3 + 3; y++) {
                    for (int x = squareX * 3; x < squareX * 3 + 3; x++) {
                        assertTrue(squareNumbers.add(grid[y][x]),
                            "Square [" + squareY + "][" + squareX + "] contains duplicate: " + grid[y][x]);
                    }
                }
                assertEquals(9, squareNumbers.size());
            }
        }
    }
    
    @Test
    void testShowSolutionTriggersListener() {
        AtomicBoolean solutionShown = new AtomicBoolean(false);
        game.setShowSolutionListener(grid -> solutionShown.set(true));
        
        game.newGame(new Random(42));
        game.showGridSolution();
        
        assertTrue(solutionShown.get());
    }
    
    @Test
    void testGetGridReturnsCopy() {
        game.newGame(new Random(42));
        int[][] grid1 = game.getGrid();
        int[][] grid2 = game.getGrid();
        
        assertNotSame(grid1, grid2);
        
        grid1[0][0] = 999;
        assertNotEquals(999, game.getGrid()[0][0]);
    }
    
    @Test
    void testDifferentSeedsProduceDifferentGrids() {
        Game game1 = new Game();
        Game game2 = new Game();
        
        game1.newGame(new Random(1));
        game2.newGame(new Random(2));
        
        int[][] grid1 = game1.getGrid();
        int[][] grid2 = game2.getGrid();
        
        boolean different = false;
        for (int y = 0; y < 9 && !different; y++) {
            for (int x = 0; x < 9 && !different; x++) {
                if (grid1[y][x] != grid2[y][x]) {
                    different = true;
                }
            }
        }
        
        assertTrue(different, "Different seeds should produce different grids");
    }
}
