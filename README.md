# Minesweeper Game Engine

A terminal-based implementation of the classic Minesweeper logic puzzle game, featuring recursive flood-fill exploration and intelligent mine placement algorithms.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=java&logoColor=white) ![License](https://img.shields.io/badge/License-MIT-green)

## 🎮 Overview

This project implements a fully functional Minesweeper game that runs in the terminal. The game features a 9x9 grid with randomly placed mines, where players must use logic and deduction to explore all safe cells without detonating any mines.

**Key Features:**
- Recursive flood-fill algorithm for automatic cell exploration
- Intelligent mine placement with collision detection
- Input validation and error handling
- Multiple difficulty levels (beginner, intermediate, expert)
- Clean, intuitive terminal interface

## 🛠️ Technical Implementation

### Core Algorithms

**Flood-Fill Algorithm**: When a player selects a cell with no adjacent mines, the program recursively explores all connected safe cells until reaching cells adjacent to mines. This creates the characteristic "cleared area" effect seen in Minesweeper.

**Random Mine Placement**: Mines are placed using randomization with collision detection to ensure:
- Even distribution across the board
- No overlapping mines
- Specified mine count maintained

**Adjacent Mine Counting**: For each non-mine cell, the algorithm counts mines in all 8 surrounding cells (horizontal, vertical, and diagonal).

### Data Structures

- **2D Integer Array (board)**: Stores mine locations (-1) and adjacent mine counts (0-8)
- **2D Boolean Array (explored)**: Tracks which cells have been revealed
- **2D Integer Array (mines)**: Records exact row/column positions of all mines
- **1D Integer Array (choice)**: Captures player's current cell selection

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Terminal/Command Prompt

### Installation

```bash
# Clone the repository
git clone https://github.com/JRG44/minesweeper-java.git
cd minesweeper-java

# Compile the program
javac Minesweeper.java

# Run the game (beginner level)
java Minesweeper
```

### Playing Different Difficulty Levels

```bash
# Beginner: 9x9 board, 10 mines
java Minesweeper

# Intermediate: 16x16 board, 40 mines
java Minesweeper intermediate

# Expert: 30x16 board, 99 mines
java Minesweeper expert
```

## 🎯 How to Play

1. **Starting the Game**: The board displays as a 9x9 grid of periods (.), representing unexplored cells
2. **Selecting a Cell**: Enter the row and column coordinates (0-indexed)
3. **Game Rules**:
   - If you select a mine: **Game Over** (all mines revealed as 'x')
   - If the cell has adjacent mines: Number displays showing count
   - If the cell has no adjacent mines: Flood-fill reveals safe area
   - Clear all non-mine cells: **You Win!** (mines shown as '*')

### Visual Legend

| Symbol | Meaning |
|--------|---------|
| `.` | Unexplored cell |
| ` ` (space) | Explored cell with no adjacent mines |
| `1-8` | Number of adjacent mines |
| `x` | Detonated mine (game lost) |
| `*` | Mine location (game won) |

## 📊 Game States

### Start State
All cells unexplored, waiting for first player selection.

### Mid-Game
Mix of explored and unexplored cells, with numbers indicating mine proximity.

### Win Condition
All non-mine cells explored successfully. Mines marked with '*'.

### Lose Condition
Mine detonated. All mine locations revealed with 'x'.

## 🏗️ Architecture

### Method Overview

| Method | Purpose | Key Algorithm |
|--------|---------|---------------|
| `setMines()` | Place mines randomly | Collision detection |
| `countAdjacentMines()` | Calculate mine proximity | 8-directional search |
| `floodFill()` | Recursive exploration | Depth-first traversal |
| `getUserChoice()` | Input validation | Boundary checking |
| `isGameOver()` | Win/lose detection | State verification |
| `showBoard()` | Display game state | Conditional rendering |

### Object-Oriented Design

The implementation demonstrates key OOP principles:
- **Encapsulation**: Methods handle specific responsibilities
- **Abstraction**: Complex algorithms hidden in well-named methods
- **Modularity**: Easy to modify board size and mine count
- **Reusability**: Methods designed for different difficulty levels

## 🧪 Example Gameplay

```
     0 1 2 3 4 5 6 7 8
   +-------------------+
 0 | . . . . . . . . . |
 1 | . . . . . . . . . |
 2 | . . . . . . . . . |
 3 | . . . . . . . . . |
 4 | . . . . . . . . . |
 5 | . . . . . . . . . |
 6 | . . . . . . . . . |
 7 | . . . . . . . . . |
 8 | . . . . . . . . . |
   +-------------------+

Enter row and column: 4 4

     0 1 2 3 4 5 6 7 8
   +-------------------+
 0 | . . . . . . . . . |
 1 | . . . . . . . . . |
 2 | . . . 1         1 |
 3 | . . . 1       1 2 |
 4 | . . . 1       1 1 |
 5 | . . . 1           |
 6 | . . . 1           |
 7 | . . . 1         1 |
 8 | . . . . . . . . . |
   +-------------------+
```

## 🎓 Learning Outcomes

This project demonstrates proficiency in:
- **Algorithm Design**: Recursive flood-fill and random placement
- **Data Structure Usage**: Multi-dimensional arrays and boolean tracking
- **Input Validation**: Robust error handling and user feedback
- **Game State Management**: Tracking explored cells and win/lose conditions
- **Code Organization**: Clean methods with single responsibilities
- **Edge Case Handling**: Boundary checks and collision detection

## 🔧 Technical Challenges Solved

1. **Recursive Flood-Fill**: Implemented depth-first search to explore connected safe cells
2. **Mine Collision Detection**: Ensured no overlapping mines during random placement
3. **Boundary Validation**: Prevented array index out of bounds errors
4. **State Tracking**: Managed game state across multiple 2D arrays
5. **Scalability**: Designed for easy modification to different board sizes

## 📝 Code Quality

- Clean, readable variable names
- Comprehensive comments explaining logic
- Proper indentation and spacing
- Modular method design
- Error handling for invalid inputs

## 🚀 Future Enhancements

Potential improvements for future versions:
- [ ] Graphical user interface (GUI)
- [ ] Flagging system to mark suspected mines
- [ ] Timer and scoring system
- [ ] Save/load game functionality
- [ ] Hint system for beginners
- [ ] Custom board sizes

## 📜 License

This project is licensed under the MIT License.

## 👤 Author

**Joseph Grottola**
- GitHub: [@JRG44](https://github.com/JRG44)
- Email: joey.grottola@gmail.com
- LinkedIn: [Joseph Grottola](https://linkedin.com/in/josephgrottola)

## 🙏 Acknowledgments

- Classic Minesweeper game mechanics
- Flood-fill algorithm inspiration from computer graphics
- Object-oriented programming principles

---

**Note**: This project showcases fundamental computer science concepts including recursion, array manipulation, algorithm design, and object-oriented programming in Java.
