import { useCallback } from 'react'
import DifficultySelector from './components/DifficultySelector'
import Header from './components/Header'
import Board from './components/Board'
import useGame from './hooks/useGame'
import './App.css'

export default function App() {
  const { game, loading, newlyRevealedSet, lastClickedCell, startGame, revealCell, flagCell, chordCell } = useGame()

  const handleReset = useCallback(() => {
    if (game?.difficulty) startGame(game.difficulty)
  }, [game, startGame])

  const panelClass = [
    'game-panel glass',
    game?.status === 'WON' ? 'status-won' : '',
    game?.status === 'LOST' ? 'status-lost' : ''
  ].filter(Boolean).join(' ')

  return (
    <div className="app">
      <div className="aurora" aria-hidden="true" />

      <div className="app-content">
        <h1 className="title">
          <span className="title-icon">💣</span>
          Minesweeper
        </h1>

        <DifficultySelector
          onSelect={startGame}
          current={game?.difficulty}
          disabled={loading}
        />

        {game ? (
          <div className={panelClass}>
            <Header
              totalMines={game.totalMines}
              flagCount={game.flagCount}
              status={game.status}
              elapsedTime={game.elapsedTime}
              firstClick={game.firstClick}
              gameId={game.id}
              onReset={handleReset}
            />
            <Board
              game={game}
              newlyRevealedSet={newlyRevealedSet}
              lastClickedCell={lastClickedCell}
              onReveal={revealCell}
              onFlag={flagCell}
              onChord={chordCell}
            />
          </div>
        ) : (
          <div className="welcome glass">
            <div className="welcome-icon">💣</div>
            <p className="welcome-text">Choose a difficulty to begin</p>
            <p className="welcome-sub">Right-click to flag · Click numbers to chord</p>
          </div>
        )}
      </div>
    </div>
  )
}
