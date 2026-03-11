// Tic Tac Toe - JavaScript Client
// This file handles all the frontend logic and communicates with the REST API

// API Base URL - points to the Spring Boot backend
const API_URL = 'http://localhost:8080/api/game';

// Get DOM elements
const board = document.getElementById('board');
const cells = document.querySelectorAll('.cell');
const statusDisplay = document.getElementById('status');
const resetBtn = document.getElementById('resetBtn');

// Current game state (for local tracking)
let currentPlayer = 'X';
let gameOver = false;

/**
 * Initialize the game when the page loads
 * This is called automatically when the script runs
 */
async function initGame() {
    try {
        // Call the API to start a new game
        const response = await fetch(`${API_URL}/start`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        
        // Parse the JSON response
        const gameStatus = await response.json();
        
        // Update the UI with the initial game state
        updateBoard(gameStatus.board);
        updateStatus(gameStatus.message);
        currentPlayer = gameStatus.currentPlayer;
        gameOver = gameStatus.gameOver;
        
    } catch (error) {
        console.error('Error initializing game:', error);
        statusDisplay.textContent = 'Error connecting to server. Make sure the backend is running!';
    }
}

/**
 * Make a move when a cell is clicked
 * @param {number} row - The row index (0, 1, or 2)
 * @param {number} col - The column index (0, 1, or 2)
 */
async function makeMove(row, col) {
    // Don't allow moves if game is over or cell is already filled
    if (gameOver) {
        return;
    }
    
    const cell = document.querySelector(`.cell[data-row="${row}"][data-col="${col}"]`);
    if (cell.classList.contains('x') || cell.classList.contains('o')) {
        return;
    }
    
    try {
        // Send the move to the API
        const response = await fetch(`${API_URL}/move`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            // Send row and column as JSON
            body: JSON.stringify({ row: row, col: col })
        });
        
        // Parse the response
        const gameStatus = await response.json();
        
        // Update the board with the new state
        updateBoard(gameStatus.board);
        updateStatus(gameStatus.message);
        
        // Update game state
        currentPlayer = gameStatus.currentPlayer;
        gameOver = gameStatus.gameOver;
        
    } catch (error) {
        console.error('Error making move:', error);
        statusDisplay.textContent = 'Error making move. Is the server running?';
    }
}

/**
 * Update the visual board based on the game state
 * @param {Array} board - 2D array representing the board
 */
function updateBoard(board) {
    // Loop through each cell and update its content
    for (let row = 0; row < 3; row++) {
        for (let col = 0; col < 3; col++) {
            // Find the corresponding DOM element
            const cell = document.querySelector(`.cell[data-row="${row}"][data-col="${col}"]`);
            
            // Get the value from the board array
            const value = board[row][col];
            
            // Clear previous classes
            cell.classList.remove('x', 'o', 'winner', 'disabled');
            
            // Set the cell content and styling based on the value
            if (value === 'X') {
                cell.textContent = 'X';
                cell.classList.add('x');
            } else if (value === 'O') {
                cell.textContent = 'O';
                cell.classList.add('o');
            } else {
                cell.textContent = '';
            }
        }
    }
    
    // If game is over, disable all cells
    if (gameOver) {
        cells.forEach(cell => cell.classList.add('disabled'));
    }
}

/**
 * Update the status message
 * @param {string} message - The message to display
 */
function updateStatus(message) {
    statusDisplay.textContent = message;
    
    // Change color based on game state
    if (message.includes('wins')) {
        statusDisplay.style.color = '#2ecc71'; // Green for winner
    } else if (message.includes('draw') || message.includes('Draw')) {
        statusDisplay.style.color = '#f39c12'; // Orange for draw
    } else {
        statusDisplay.style.color = 'white'; // White for in-progress
    }
}

/**
 * Reset the game - start a new game
 */
async function resetGame() {
    try {
        // Call the API to start a new game
        const response = await fetch(`${API_URL}/start`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        
        const gameStatus = await response.json();
        
        // Reset local state
        gameOver = false;
        
        // Update the UI
        updateBoard(gameStatus.board);
        updateStatus(gameStatus.message);
        currentPlayer = gameStatus.currentPlayer;
        
    } catch (error) {
        console.error('Error resetting game:', error);
        statusDisplay.textContent = 'Error resetting game!';
    }
}

// Event Listeners

// Add click event listeners to each cell
cells.forEach(cell => {
    cell.addEventListener('click', () => {
        // Get the row and column from data attributes
        const row = parseInt(cell.getAttribute('data-row'));
        const col = parseInt(cell.getAttribute('data-col'));
        
        // Make the move
        makeMove(row, col);
    });
});

// Add click event listener to the reset button
resetBtn.addEventListener('click', resetGame);

// Initialize the game when the page loads
initGame();

