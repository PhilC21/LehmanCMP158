/*
Phillip Casimir
CMP158
Project 02: Minesweeper
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;


public class MinesweeperGUI extends JFrame {

    // ---------- Fields ----------
    private JPanel jpMain;
    private MinesweeperBoard jpBoard;

    // controls at top
    private JPanel jpControls;
    private JButton btnNewGame;
    private JButton btnReset;

    // info panel on the bottom
    private JPanel jpInfo;
    private JLabel lblGridSize;
    private JLabel lblBombs;
    private JLabel lblSafeTiles;

    // ---------- Constructor ----------
    public MinesweeperGUI() {
        jpMain = new JPanel();
        jpMain.setLayout(new BorderLayout());

        // CONTROL PANEL (New Game/Reset)
        jpControls = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnNewGame = new JButton("New Game");
        btnReset   = new JButton("Reset");

        btnNewGame.addActionListener(e -> handleNewGameButton());
        btnReset.addActionListener(e -> handleResetButton());

        jpControls.add(btnNewGame);
        jpControls.add(btnReset);

        jpMain.add(jpControls, BorderLayout.NORTH);

        // INFO PANEL
        jpInfo = new JPanel();
        jpInfo.setLayout(new GridLayout(1, 3));
        jpInfo.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        lblGridSize = new JLabel("Grid: -- x --");
        lblBombs = new JLabel("Bombs: --");
        lblSafeTiles = new JLabel("Safe tiles left: --");

        lblGridSize.setHorizontalAlignment(SwingConstants.CENTER);
        lblBombs.setHorizontalAlignment(SwingConstants.CENTER);
        lblSafeTiles.setHorizontalAlignment(SwingConstants.CENTER);

        jpInfo.add(lblGridSize);
        jpInfo.add(lblBombs);
        jpInfo.add(lblSafeTiles);

        jpMain.add(jpInfo, BorderLayout.SOUTH);

        // GAME PANEL: the actual Minesweeper grid
        jpBoard = new MinesweeperBoard(); // default grid: 10x10, 25 bombs
        jpMain.add(jpBoard, BorderLayout.CENTER);

        // add Main panel to frame
        add(jpMain);

        pack();
        setLocationRelativeTo(null);
        setTitle("Minesweeper");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
    }

    // ===== Update info panel =====
    private void updateInfoPanel(int rows, int cols, int bombs, int safeRemaining) {
        lblGridSize.setText("Grid: " + rows + " x " + cols);
        lblBombs.setText("Bombs: " + bombs);
        lblSafeTiles.setText("Safe tiles left: " + safeRemaining);
    }

    // ---------- Button Handlers ----------
    // New Game button: choose Default or Custom
    private void handleNewGameButton() {
        String[] options = { "Default", "Custom", "Cancel" };
        int choice = JOptionPane.showOptionDialog(
                this,
                "Start a new game:",
                "New Game",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            // Default
            startNewGameDefault();
        } else if (choice == 1) {
            // Custom
            startNewGameCustom();
        }
        // Cancel or closed dialog: do nothing
    }

    // Reset button: confirm + reset board with current settings
    private void handleResetButton() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Reset the current board?",
                "Reset Game",
                JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            jpBoard.resetBoard();
        }
    }

    // New Game: Default settings
    private void startNewGameDefault() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Start a new game with default settings (10 x 10, 25 bombs)?",
                "New Game - Default",
                JOptionPane.YES_NO_OPTION
        );
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        jpMain.remove(jpBoard);
        jpBoard = new MinesweeperBoard();  // uses new Grid()
        jpMain.add(jpBoard, BorderLayout.CENTER);

        jpMain.revalidate();
        jpMain.repaint();
        pack();
    }

    // New Game: Custom (rows, cols, bombs)
    private void startNewGameCustom() {
        JTextField tfRows  = new JTextField();
        JTextField tfCols  = new JTextField();
        JTextField tfBombs = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(new JLabel("Rows:"));
        panel.add(tfRows);
        panel.add(new JLabel("Columns:"));
        panel.add(tfCols);
        panel.add(new JLabel("Bombs:"));
        panel.add(tfBombs);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Custom Game Settings",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            int rows  = Integer.parseInt(tfRows.getText().trim());
            int cols  = Integer.parseInt(tfCols.getText().trim());
            int bombs = Integer.parseInt(tfBombs.getText().trim());

            if (rows <= 0 || cols <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Rows and Columns must be more than zero.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            int maxCells = rows * cols;
            if (bombs < 0 || bombs > maxCells) {
                JOptionPane.showMessageDialog(
                        this,
                        "Bombs must be between 0 and " + maxCells + ", inclusive.",
                        "Invalid Bomb Count",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            jpMain.remove(jpBoard);
            jpBoard = new MinesweeperBoard(new Grid(rows, cols, bombs));
            jpMain.add(jpBoard, BorderLayout.CENTER);

            jpMain.revalidate();
            jpMain.repaint();
            pack();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for rows, columns, and bombs.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ---------- Inner Class: MinesweeperBoard ----------
    private class MinesweeperBoard extends JPanel implements ActionListener {

        private Grid grid;
        private JButton[][] cells; // GUI buttons

        private boolean gameOver = false;

        private int safeCellsToReveal;
        private int safeCellsRevealed = 0;
        private boolean[][] revealed;
        private boolean[][] flagged;

        private int lastClickedRow = -1;
        private int lastClickedCol = -1;

        private ImageIcon explosionIcon;
        private ImageIcon bombIcon;
        private ImageIcon flagIcon;

        private final Color[] COUNT_COLORS = {
                null, // 0 = unused
                new Color(0, 0, 255), // 1 = Blue
                new Color(0, 128, 0), // 2 = Green
                new Color(255, 0, 0), // 3 = Red
                new Color(0, 0, 128), // 4 = Dark Blue/Navy?
                new Color(150, 75, 0), // 5 = Brown
                new Color(0, 255, 255), // 6 = Cyan
                new Color(0, 0, 0), // 7 = Black
                new Color(64, 64, 64) // 8 = Dark Gray
        };

        // Default: use default Grid()
        private MinesweeperBoard() {
            this(new Grid()); // 10x10, 25 bombs
        }

        private MinesweeperBoard(Grid grid) {
            this.grid = grid;

            int rows = grid.getNumRows();
            int cols = grid.getNumColumns();

            cells = new JButton[rows][cols];
            revealed = new boolean[rows][cols];
            flagged = new boolean[rows][cols];

            // total safe cells = all cells - bombs
            safeCellsToReveal = rows * cols - grid.getNumBombs();
            safeCellsRevealed = 0;
            gameOver = false;
            lastClickedRow = -1;
            lastClickedCol = -1;

            // explosion image setup
            explosionIcon = new ImageIcon(
                    Objects.requireNonNull(
                            getClass().getResource("/images/explosion.png")
                    )
            );
            Image rawExp = explosionIcon.getImage();
            Image scaledExp = rawExp.getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            explosionIcon = new ImageIcon(scaledExp);

            // bomb image setup
            bombIcon = new ImageIcon(
                    Objects.requireNonNull(
                            getClass().getResource("/images/bomb.png")
                    )
            );
            Image rawBomb = bombIcon.getImage();
            Image scaledBomb = rawBomb.getScaledInstance(25, 25, Image.SCALE_SMOOTH);
            bombIcon = new ImageIcon(scaledBomb);

            // flag image setup
            flagIcon = new ImageIcon(
                    Objects.requireNonNull(
                            getClass().getResource("/images/flag.png")
                    )
            );
            Image rawFlag = flagIcon.getImage();
            Image scaledFlag = rawFlag.getScaledInstance(25, 25, Image.SCALE_SMOOTH);
            flagIcon = new ImageIcon(scaledFlag);

            setLayout(new GridLayout(rows, cols));
            buildBoard();

            // initialize info panel
            updateInfoPanel(rows, cols, grid.getNumBombs(), safeCellsToReveal - safeCellsRevealed);
        }

        // create JButton grid and hook up listeners
        private void buildBoard() {
            for (int r = 0; r < cells.length; r++) {
                for (int c = 0; c < cells[0].length; c++) {
                    JButton btn = new JButton("");   // hide content for now
                    btn.setPreferredSize(new Dimension(45, 45));

                    // store coordinates in the button to be retrieved later
                    btn.putClientProperty("row", r);
                    btn.putClientProperty("col", c);

                    activeCellButton(btn);

                    btn.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mousePressed(MouseEvent e) {
                            if (gameOver) return;

                            // right click toggles flag
                            if (SwingUtilities.isRightMouseButton(e)) {
                                int row = (int) btn.getClientProperty("row");
                                int col = (int) btn.getClientProperty("col");
                                toggleFlag(row, col);
                            }
                        }
                    });

                    btn.addActionListener(this); // each button uses this listener
                    cells[r][c] = btn;
                    add(btn); // add to this panel
                }
            }
        }

        private void toggleFlag(int row, int col) {
            // can't flag revealed cells
            if (revealed[row][col]) {
                return;
            }

            flagged[row][col] = !flagged[row][col];

            JButton btn = cells[row][col];
            if (flagged[row][col]) {
                btn.setIcon(flagIcon);
                btn.setText(""); // ensure no number text
            } else {
                btn.setIcon(null);
                btn.setText("");
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (gameOver) {
                return; // ignore all clicks after game over
            }

            JButton btnClicked = (JButton) e.getSource();

            // retrieve row/col from client properties
            int row = (int) btnClicked.getClientProperty("row");
            int col = (int) btnClicked.getClientProperty("col");

            // don't allow revealing flagged tiles
            if (flagged[row][col]) {
                return;
            }

            // debug: show that clicks are working
//            System.out.println("Clicked: (" + row + ", " + col + ")");

            if (grid.isBombAtLocation(row, col)) {
                // remember which bomb was actually clicked
                lastClickedRow = row;
                lastClickedCol = col;

                // bomb clicked: game over
                gameOver = true;
                revealAllCells();

                // debug: Game Over message
                System.out.println("Game over: Bomb clicked at (" + row + ", " + col + ")");

                JOptionPane.showMessageDialog(
                        MinesweeperGUI.this,
                        "BOOM!!! You hit a bomb.",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE
                );

                promptPlayAgain();
            } else {
                revealSafeCell(row, col);

                // check win condition
                if (safeCellsRevealed == safeCellsToReveal) {
                    gameOver = true;
                    revealAllCells();  // show everything
                    // debug: Winner, winner! Chicken dinner!
                    System.out.println("You win! All safe cells revealed.");

                    JOptionPane.showMessageDialog(
                            MinesweeperGUI.this,
                            "Way to survive! Congrats!",
                            "Winner",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    promptPlayAgain();
                }
            }
        }

        private void promptPlayAgain() {
            int choice = JOptionPane.showConfirmDialog(
                    MinesweeperGUI.this,
                    "Would you like to play again?",
                    "Play Again",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                resetBoard();
            } else if (choice == JOptionPane.NO_OPTION) {
                System.exit(0);
            }
        }

        private void resetBoard() {
            // create a new Grid with the same dimensions and bomb count
            int rows = grid.getNumRows();
            int cols = grid.getNumColumns();
            int bombs = grid.getNumBombs();

            grid = new Grid(rows, cols, bombs);

            // reset game state
            gameOver = false;
            safeCellsRevealed = 0;
            safeCellsToReveal = rows * cols - grid.getNumBombs();
            lastClickedRow = -1;
            lastClickedCol = -1;
            revealed = new boolean[rows][cols];
            flagged = new boolean[rows][cols];

            updateInfoPanel(rows, cols, grid.getNumBombs(), safeCellsToReveal);

            // reset each button visually
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    JButton btn = cells[r][c];

                    activeCellButton(btn);
                }
            }

            revalidate();
            repaint();
        }

        private void revealSafeCell(int row, int col) {
            int count = grid.getCountAtLocation(row, col);

            if (count == 0) {
                floodReveal(row, col); // recursive auto-reveal
            } else {
                revealSingleCell(row, col, count);
            }
        }

        private void floodReveal(int row, int col) {
            int rows = grid.getNumRows();
            int cols = grid.getNumColumns();

            // out-of-bounds check
            if (row < 0 || row >= rows || col < 0 || col >= cols) {
                return;
            }

            // don't reveal bombs
            if (grid.isBombAtLocation(row, col)) {
                return;
            }

            // if already revealed, return
            if (revealed[row][col]) {
                return;
            }

            // don't reveal flagged tiles via flood
            if (flagged[row][col]) {
                return;
            }

            int count = grid.getCountAtLocation(row, col);

            // reveal this single cell (delegated)
            revealSingleCell(row, col, count);

            // if count > 0, stop recursion here
            if (count > 0) {
                return;
            }

            // recursively reveal all 8 neighbors
            for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
                for (int colOffset = -1; colOffset <= 1; colOffset++) {
                    if (rowOffset == 0 && colOffset == 0) {
                        continue; // skip itself
                    }

                    floodReveal(row + rowOffset, col + colOffset);
                }
            }
        }


        // reveal a single safe cell (no bomb)
        private void revealSingleCell(int row, int col, int count) {
            JButton btn = cells[row][col];

            // ignore if already revealed
            if (revealed[row][col]) {
                return;
            }

            // don't reveal flagged tile
            if (flagged[row][col]) {
                return;
            }

            // debug: Reveal clicked cell message
            System.out.println("Revealing (" + row + ", " + col + ") Bomb count = " + count);

            revealed[row][col] = true;

            displaySafeCell(row, col, count);
            disableCellButton(btn);

            safeCellsRevealed++;

            updateInfoPanel(
                    grid.getNumRows(), grid.getNumColumns(), grid.getNumBombs(),
                    safeCellsToReveal - safeCellsRevealed);
        }

        private void revealAllCells() {
            int rows = grid.getNumRows();
            int cols = grid.getNumColumns();

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    JButton btn = cells[r][c];

                    // remove flags when revealing everything
                    flagged[r][c] = false;
                    btn.setIcon(null);
                    btn.setText("");

                    if (grid.isBombAtLocation(r, c)) {
//                        btn.setText("B");
//                        btn.setForeground(Color.RED);
                        // clicked bomb = go boom, other bombs = bomb icon
                        if (r == lastClickedRow && c == lastClickedCol) {
                            btn.setIcon(explosionIcon); // show explosion icon in last clicked cell
                        } else {
                            btn.setIcon(bombIcon); // show bomb icon otherwise
                        }
                        btn.setText(""); // clear any text
                    } else {
                        int count = grid.getCountAtLocation(r, c);
                        displaySafeCell(r, c, count);
                    }

                    disableCellButton(btn);
                    revealed[r][c] = true;
                }
            }
        }

        // Helper to display a safe cell's count (0 = blank)
        private void displaySafeCell(int row, int col, int count) {
            JButton btn = cells[row][col];

            if (count == 0) {
                btn.setText("");
                return;
            }

            btn.setText(Integer.toString(count));
            btn.setForeground(COUNT_COLORS[count]);
        }

        private void activeCellButton(JButton btn) {
            btn.setBackground(new Color(81,99, 74));
            btn.setIcon(null);
            btn.setText("");
            btn.setFocusable(true);
            btn.setOpaque(true);
            btn.setEnabled(true);
        }

        private void disableCellButton(JButton btn) {
//            btn.setEnabled(false);
            btn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
            btn.setBackground(Color.LIGHT_GRAY);
            btn.setFocusable(false);
        }
    }
}