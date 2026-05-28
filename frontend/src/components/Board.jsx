import { useMemo } from 'react'
import Cell from './Cell'
import './Board.css'

export default function Board({ game, newlyRevealedSet, lastClickedCell, onReveal, onFlag, onChord }) {
  const { cells, rows, cols, status } = game

  const cellSize = cols > 20 ? 30 : cols > 10 ? 36 : 44

  const grid = useMemo(() => {
    const g = Array.from({ length: rows }, () => Array(cols).fill(null))
    cells.forEach(cell => { g[cell.row][cell.col] = cell })
    return g
  }, [cells, rows, cols])

  const getDelay = (row, col) => {
    if (!lastClickedCell) return 0
    const dr = row - lastClickedCell.row
    const dc = col - lastClickedCell.col
    return Math.round(Math.sqrt(dr * dr + dc * dc) * 38)
  }

  return (
    <div
      className="board"
      style={{
        gridTemplateColumns: `repeat(${cols}, ${cellSize}px)`,
        gridTemplateRows: `repeat(${rows}, ${cellSize}px)`,
      }}
      onContextMenu={e => e.preventDefault()}
    >
      {grid.flat().map(cell => {
        const key = `${cell.row},${cell.col}`
        const isNew = newlyRevealedSet.has(key)
        return (
          <Cell
            key={key}
            cell={cell}
            size={cellSize}
            isNewlyRevealed={isNew}
            revealDelay={isNew ? getDelay(cell.row, cell.col) : 0}
            gameStatus={status}
            onReveal={() => onReveal(cell.row, cell.col)}
            onFlag={e => { e.preventDefault(); onFlag(cell.row, cell.col) }}
            onChord={() => onChord(cell.row, cell.col)}
          />
        )
      })}
    </div>
  )
}
