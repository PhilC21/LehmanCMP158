/*
Phillip Casimir
CMP158
Project 02: Minesweeper
*/

public class Tester {
    public static void main(String[] args) {
        Grid g1 = new Grid(); // Default: 10x10, 25 bombs
        Grid g2 = new Grid(8, 8); // Overloaded: Custom Grid, 25 bombs
        Grid g3 = new Grid(8, 8, 12); // Fully Overloaded: Custom Grid, numBombs

        System.out.println("=== BOMB GRID ===");
        printBombGrid(g3);

        System.out.println("\n=== COUNT GRID ===");
        printCountGrid(g3);

    }

    // print bombGrid: B = bomb, O = empty
    private static void printBombGrid(Grid g) {
        boolean[][] bombs = g.getBombGrid();

        for (int r = 0; r < bombs.length; r++) {
            for (int c = 0; c < bombs[0].length; c++) {
                if (bombs[r][c]) {
                    System.out.print(" B ");
                } else {
                    System.out.print(" O ");
                }
            }
            System.out.println();
        }
    }

    // print countGrid with numbers
    private static void printCountGrid(Grid g) {
        int[][] counts = g.getCountGrid();

        for (int r = 0; r < counts.length; r++) {
            for (int c = 0; c < counts[0].length; c++) {
                System.out.print(" " + counts[r][c] + " ");
            }
            System.out.println();
        }
    }
}
