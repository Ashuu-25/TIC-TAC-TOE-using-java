import java.util.Scanner;

/**
 * Tic Tac Toe Game - Console-based implementation
 */
public class TicTacToe {
    
    private char[][] board;
    private char currentPlayer;
    private Scanner scanner;
    
    public TicTacToe() {
        board = new char[3][3];
        currentPlayer = 'X';
        scanner = new Scanner(System.in);
        initializeBoard();
    }
    
    /**
     * Initialize the game board with empty cells
     */
    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Display the current state of the game board
     */
    public void displayBoard() {
        System.out.println("\n");
        System.out.println("  1   2   3");
        System.out.println(" ┌───┬───┬───┐");
        
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + " │");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " │");
            }
            System.out.println();
            
            if (i < 2) {
                System.out.println(" ├───┼───┼───┤");
            }
        }
        
        System.out.println(" └───┴───┴───┘\n");
    }
    
    /**
     * Check if a move is valid
     */
    private boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ';
    }
    
    /**
     * Make a move on the board
     */
    private boolean makeMove(int row, int col) {
        if (isValidMove(row, col)) {
            board[row][col] = currentPlayer;
            return true;
        }
        return false;
    }
    
    /**
     * Check if current player has won
     */
    private boolean checkWin() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && 
                board[i][1] == currentPlayer && 
                board[i][2] == currentPlayer) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == currentPlayer && 
                board[1][j] == currentPlayer && 
                board[2][j] == currentPlayer) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0] == currentPlayer && 
            board[1][1] == currentPlayer && 
            board[2][2] == currentPlayer) {
            return true;
        }
        
        if (board[0][2] == currentPlayer && 
            board[1][1] == currentPlayer && 
            board[2][0] == currentPlayer) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Check if the game is a draw
     */
    private boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return !checkWin();
    }
    
    /**
     * Switch to the other player
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Get player input for their move
     */
    private int[] getPlayerMove() {
        int[] position = new int[2];
        
        while (true) {
            System.out.print("Player " + currentPlayer + ", enter your move (row col): ");
            String input = scanner.nextLine().trim();
            
            String[] parts = input.split("\\s+");
            
            if (parts.length != 2) {
                System.out.println("Invalid input! Please enter two numbers (row and column).");
                continue;
            }
            
            try {
                int row = Integer.parseInt(parts[0]) - 1;
                int col = Integer.parseInt(parts[1]) - 1;
                
                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("Invalid position! Row and column must be between 1 and 3.");
                    continue;
                }
                
                if (!isValidMove(row, col)) {
                    System.out.println("That cell is already taken! Choose another.");
                    continue;
                }
                
                position[0] = row;
                position[1] = col;
                break;
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
            }
        }
        
        return position;
    }
    
    /**
     * Main game loop
     */
    public void playGame() {
        System.out.println("=================================");
        System.out.println("     WELCOME TO TIC TAC TOE      ");
        System.out.println("=================================");
        System.out.println("\nInstructions:");
        System.out.println("- Enter row and column numbers (1-3)");
        System.out.println("- Player X goes first");
        System.out.println("- Get 3 in a row to win!\n");
        
        boolean gameRunning = true;
        
        while (gameRunning) {
            displayBoard();
            
            int[] move = getPlayerMove();
            makeMove(move[0], move[1]);
            
            if (checkWin()) {
                displayBoard();
                System.out.println("=================================");
                System.out.println("  CONGRATULATIONS! Player " + currentPlayer + " WINS!  ");
                System.out.println("=================================");
                gameRunning = false;
            } else if (checkDraw()) {
                displayBoard();
                System.out.println("=================================");
                System.out.println("       IT'S A DRAW!              ");
                System.out.println("=================================");
                gameRunning = false;
            } else {
                switchPlayer();
            }
        }
        
        // Ask to play again
        System.out.print("\nDo you want to play again? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        
        if (response.equals("y") || response.equals("yes")) {
            initializeBoard();
            currentPlayer = 'X';
            playGame();
        } else {
            System.out.println("\nThanks for playing! Goodbye!");
        }
        
        scanner.close();
    }
    
    /**
     * Main method to start the game
     */
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.playGame();
    }
}

