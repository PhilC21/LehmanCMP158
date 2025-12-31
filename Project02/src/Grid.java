/*
Phillip Casimir
CMP158
Project 02: Minesweeper

YouTube Link: String

Code was uploaded to GitHub as well.
GitHub Link: https://github.com/PhilC21/LehmanCMP158/tree/main/Project02

Note: I'm gonna keep working on this to add the right-click flag functionality as well as some sound effects.
*/

import java.util.Random;

public class Grid {

    // ------------ Fields ------------
    private boolean[][] bombGrid; // true if a bomb is in that cell
    private int[][] countGrid; // number of bombs in the 8-neighbors + itself
    private int numRows;
    private int numColumns;
    private int numBombs;

    // ------------ Constructors ------------

    // Default: 10 x 10 grid, 25 bombs
    public Grid() {
        this(10, 10, 25);
    }

    // Overloaded: rows x columns grid, with default 25 bombs
    public Grid(int rows, int columns) {
        this(rows, columns, 25);
    }

    // Fully Overloaded: rows x columns grid, with numBombs bombs
    public Grid(int rows, int columns, int numBombs) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("Rows and Columns must be positive.");
        }

        this.numRows = rows;
        this.numColumns = columns;

        int maxBombs = rows * columns;

        if (numBombs < 0) {
            this.numBombs = 0;
        } else if (numBombs > maxBombs) {
            this.numBombs = maxBombs;
        } else {
            this.numBombs = numBombs;
        }

        createBombGrid();
        createCountGrid();
    }

    // ------------ Getters/Accessors ------------

    public int getNumRows() {
        return numRows;
    }

    public int getNumColumns() {
        return numColumns;
    }

    public int getNumBombs() {
        return numBombs;
    }

    // return a copy of the bombGrid
    public boolean[][] getBombGrid() {
        boolean[][] copy = new boolean[numRows][numColumns];
        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numColumns; c++) {
                copy[r][c] = bombGrid[r][c];
            }
        }
        return copy;
    }

    // return a copy of the countGrid
    public int[][] getCountGrid() {
        int[][] copy = new int[numRows][numColumns];

        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numColumns; c++) {
                copy[r][c] = countGrid[r][c];
            }
        }
        return copy;
    }

    // ------------ Query methods ------------

    // return true if there is a bomb at (row, column)
    public boolean isBombAtLocation(int row, int column) {
        return bombGrid[row][column];
    }

    // return number stored in the countGrid for (row, column)
    public int getCountAtLocation(int row, int column) {
        return countGrid[row][column];
    }

    // ------------ Helper Methods ------------

    // createBombGrid(): create the bomb grid and randomly distribute bombs
    private void createBombGrid() {
        bombGrid = new boolean[numRows][numColumns];

        Random rand = new Random();
        int bombsPlaced = 0;

        // keep placing bombs until numBombs is met; avoid duplicates
        while (bombsPlaced < numBombs) {
            int r = rand.nextInt(numRows);
            int c = rand.nextInt(numColumns);

            if (!bombGrid[r][c]) {
                bombGrid[r][c] = true;
                bombsPlaced++;
            }
        }
    }

    // createCountGrid(): build the bomb count grid using bombGrid
    private void createCountGrid() {
        countGrid = new int[numRows][numColumns];

        for (int baseRow = 0; baseRow < numRows; baseRow++) {
            for (int baseCol = 0; baseCol < numColumns; baseCol++) {

                int bombCount = 0;

                for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
                    for (int colOffset = -1; colOffset <= 1; colOffset++) {

                        int neighborRow = baseRow + rowOffset;
                        int neighborCol = baseCol + colOffset;

                        // stay within the grid bounds
                        if (neighborRow >= 0 && neighborRow < numRows &&
                                neighborCol >= 0 && neighborCol < numColumns &&
                                bombGrid[neighborRow][neighborCol]) {

                            bombCount++;
                        }
                    }
                }

                countGrid[baseRow][baseCol] = bombCount;
            }
        }
    }
}
