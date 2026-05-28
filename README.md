# Minesweeper

A full-stack Minesweeper web app with an Apple Liquid Glass UI — evolved from a terminal-based Java class project into a Spring Boot + React application.

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-6DB33F?style=flat&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-18-61DAFB?style=flat&logo=react&logoColor=black)
![Vite](https://img.shields.io/badge/Vite-5-646CFF?style=flat&logo=vite&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green)

## Overview

Classic Minesweeper with a modern twist. The backend handles all game logic via a REST API; the React frontend renders an animated, glassmorphic board with Apple-inspired styling.

**Features:**
- Apple Liquid Glass aesthetic — animated aurora background, frosted glass panels, backdrop-filter blur, specular highlights
- Three difficulty levels: Beginner (9×9), Intermediate (16×16), Expert (30×16)
- First-click safety — mines are placed *after* the first click, guaranteeing a safe start
- Recursive flood-fill cascade with circular ripple reveal animation
- Right-click to flag suspected mines
- Chord-clicking — click a revealed number to auto-reveal neighbors when enough flags are placed
- LCD mine counter, live timer, and face button (🙂 / 😵 / 😎)
- Win state: gold pulse glow · Lose state: board shake + all mines revealed

## Project Structure

```
minesweeper-java/
├── Minesweeper.java        # Original CLI implementation (preserved)
├── backend/                # Spring Boot REST API
│   ├── pom.xml
│   └── src/main/java/com/minesweeper/
│       ├── MinesweeperApplication.java
│       ├── config/WebConfig.java
│       ├── controller/GameController.java
│       ├── model/          # Cell, Game, GameStatus, Difficulty
│       └── service/GameService.java
└── frontend/               # React + Vite
    └── src/
        ├── api/gameApi.js
        ├── hooks/useGame.js
        └── components/     # Board, Cell, Header, DifficultySelector
```

## Getting Started

### Prerequisites

- Java 17+
- Maven
- Node.js 18+

### Run

**Terminal 1 — backend:**
```bash
cd backend
mvn spring-boot:run
# Starts on http://localhost:8080
```

**Terminal 2 — frontend:**
```bash
cd frontend
npm install
npm run dev
# Opens at http://localhost:5173
```

## API Reference

All endpoints return full game state.

| Method | Endpoint | Body | Description |
|--------|----------|------|-------------|
| `POST` | `/api/game` | `{ "difficulty": "BEGINNER" }` | Create a new game |
| `GET` | `/api/game/{id}` | — | Get current game state |
| `POST` | `/api/game/{id}/reveal` | `{ "row": 4, "col": 4 }` | Reveal a cell |
| `POST` | `/api/game/{id}/flag` | `{ "row": 0, "col": 0 }` | Toggle flag on a cell |
| `POST` | `/api/game/{id}/chord` | `{ "row": 3, "col": 3 }` | Chord-click a revealed number |

**Difficulty values:** `BEGINNER` · `INTERMEDIATE` · `EXPERT`

**Game status values:** `WAITING` · `PLAYING` · `WON` · `LOST`

**Cell response fields:**

```json
{
  "row": 0, "col": 0,
  "revealed": false,
  "flagged": false,
  "detonated": false,
  "adjacentMines": 0,
  "mine": false
}
```

> `mine: true` is only exposed once the game is over (prevents cheating via the API).

## How It Works

### Backend Game Logic

The game is stored in memory (`ConcurrentHashMap`) keyed by UUID. Core logic lives in `Game.java`:

- **First-click safety**: `reveal()` detects the first click, then calls `initializeMines()` with a safe zone (the clicked cell + all 8 neighbors) excluded from mine placement. Mines are placed randomly in the remaining cells.
- **Flood-fill**: When a revealed cell has 0 adjacent mines, `floodFill()` recursively reveals all connected non-mine, non-flagged neighbors — same algorithm as the original CLI project, now refactored into proper OOP.
- **Chord-click**: If a revealed numbered cell has exactly that many flagged neighbors, all unflagged neighbors are revealed at once.
- **Win detection**: Triggered when `revealedCount == rows × cols − totalMines`.

### Frontend Animation

Each cell reveal is animated with a staggered delay computed from the Euclidean distance to the clicked cell, creating a smooth circular ripple effect across the board. The aurora background uses two layered pseudo-elements with animated radial gradients.

## Original CLI Version

The original single-file terminal implementation is preserved at `Minesweeper.java`. To run it:

```bash
javac Minesweeper.java
java Minesweeper
```

The web app is a direct evolution of that codebase — the flood-fill algorithm, mine placement logic, and adjacency counting are all adapted from the original.

## Author

**Joseph Grottola**
- GitHub: [@JRG44](https://github.com/JRG44)
- Email: joey.grottola@gmail.com
- LinkedIn: [Joseph Grottola](https://linkedin.com/in/josephgrottola)

## License

MIT
