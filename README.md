# TIC-TAC-TOE-using-java
# Tic Tac Toe - Full Stack Application (Simple Version)

This is a full-stack Tic Tac Toe game with a **pure Java backend** (no Maven/Spring needed!) and HTML/CSS/JavaScript frontend.

## Project Structure

```
TIC TAC TOE/
├── index.html                    # Frontend - Main game page (open in browser)
├── style.css                     # Frontend - Styling
├── script.js                     # Frontend - JavaScript (calls the API)
├── TicTacToe.java               # Original console game (not used in web version)
├── TicTacToe.class              # Compiled console game
└── src/main/java/com/tictactoe/
    └── TicTacToeApiServer.java  # Pure Java HTTP API Server
```

## How It Works

### Backend (Pure Java - No Maven!)

**TicTacToeApiServer.java** - A simple HTTP server using Java's built-in libraries:
- Uses `com.sun.net.httpserver` (included in Java)
- No external dependencies needed!
- Just compile with `javac` and run with `java`

**API Endpoints:**
- `GET http://localhost:8080/api/game/status` - Get current game status
- `POST http://localhost:8080/api/game/start` - Start a new game
- `POST http://localhost:8080/api/game/move` - Make a move (send row & col)

### Frontend (HTML/CSS/JS)

1. **index.html** - 3x3 clickable grid
2. **style.css** - Dark theme with neon colors (X is red, O is cyan)
3. **script.js** - Calls the API and updates the board

## How to Run

### Step 1: Compile the Backend

Open a terminal in this folder and run:

```bash
cd "c:/Users/ashul/OneDrive/Desktop/TIC TAC TOE"

javac src/main/java/com/tictactoe/TicTacToeApiServer.java
```

This will create the compiled class file.

### Step 2: Run the Server

```bash
java -cp src/main/java com.tictactoe.TicTacToeApiServer
```

You should see:
```
============================================
   Tic Tac Toe API Server Started!         
============================================
Server running at: http://localhost:8080

Endpoints:
  GET  http://localhost:8080/api/game/status  - Get game status
  POST http://localhost:8080/api/game/start    - Start new game
  POST http://localhost:8080/api/game/move    - Make a move

Now open index.html in your browser to play!
============================================
```

### Step 3: Play the Game!

1. Keep the server running
2. Double-click `index.html` to open it in your browser
3. Click on cells to play!

## How to Play

1. Open `index.html` in your browser (Chrome, Firefox, etc.)
2. The game starts automatically - Player X goes first
3. Click any empty cell to place your mark
4. The frontend sends your move to the backend via API
5. The backend processes the move and returns the new game state
6. The frontend updates the board with both players' moves
7. Get 3 in a row to win!

## Troubleshooting

**Error: "Cannot connect to server"**
- Make sure the Java server is running in the terminal
- Check that port 8080 is not blocked by firewall
- The server must be running before you open index.html

**Error: "class not found"**
- Make sure you compiled the file correctly:
  ```bash
  javac src/main/java/com/tictactoe/TicTacToeApiServer.java
  ```

**Port 8080 is already in use**
- Close other applications using port 8080
- Or modify the PORT variable in TicTacToeApiServer.java to use a different port

## API Examples

### Start New Game
```bash
curl -X POST http://localhost:8080/api/game/start
```
Response: `{"board":[[" "," "," "],...], "currentPlayer":"X", "gameState":"IN_PROGRESS", ...}`

### Make a Move
```bash
curl -X POST http://localhost:8080/api/game/move -H "Content-Type: application/json" -d "{\"row \"col\": 1}"
```
Response: `{"board\": 0,":[[" ","X"," "],...], "currentPlayer":"O", "gameState":"IN_PROGRESS", ...}`

### Get Status
```bash
curl http://localhost:8080/api/game/status
```

