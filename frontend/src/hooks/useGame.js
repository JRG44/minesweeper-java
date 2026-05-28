import { useState, useCallback, useRef } from 'react'
import * as api from '../api/gameApi'

export default function useGame() {
  const [game, setGame] = useState(null)
  const [difficulty, setDifficulty] = useState(null)
  const [newlyRevealedSet, setNewlyRevealedSet] = useState(new Set())
  const [lastClickedCell, setLastClickedCell] = useState(null)
  const [loading, setLoading] = useState(false)
  const prevRevealedRef = useRef(new Set())

  const updateGame = useCallback((newGame, clickRow, clickCol, diff) => {
    const newRevealed = new Set()
    newGame.cells.forEach(cell => {
      if (cell.revealed) {
        const key = `${cell.row},${cell.col}`
        if (!prevRevealedRef.current.has(key)) newRevealed.add(key)
      }
    })

    const allRevealed = new Set()
    newGame.cells.forEach(cell => {
      if (cell.revealed) allRevealed.add(`${cell.row},${cell.col}`)
    })
    prevRevealedRef.current = allRevealed

    setNewlyRevealedSet(newRevealed)
    if (clickRow !== undefined) setLastClickedCell({ row: clickRow, col: clickCol })
    setGame({ ...newGame, difficulty: diff ?? difficulty })
  }, [difficulty])

  const startGame = useCallback(async (diff) => {
    setLoading(true)
    setDifficulty(diff)
    prevRevealedRef.current = new Set()
    setNewlyRevealedSet(new Set())
    setLastClickedCell(null)
    try {
      const newGame = await api.createGame(diff)
      setGame({ ...newGame, difficulty: diff })
    } finally {
      setLoading(false)
    }
  }, [])

  const revealCell = useCallback(async (row, col) => {
    if (!game || game.status === 'WON' || game.status === 'LOST') return
    try {
      const newGame = await api.revealCell(game.id, row, col)
      updateGame(newGame, row, col)
    } catch (e) {
      console.error(e)
    }
  }, [game, updateGame])

  const flagCell = useCallback(async (row, col) => {
    if (!game || game.status === 'WON' || game.status === 'LOST') return
    try {
      const newGame = await api.flagCell(game.id, row, col)
      setGame(prev => ({ ...newGame, difficulty: prev?.difficulty }))
    } catch (e) {
      console.error(e)
    }
  }, [game])

  const chordCell = useCallback(async (row, col) => {
    if (!game || game.status === 'WON' || game.status === 'LOST') return
    try {
      const newGame = await api.chordCell(game.id, row, col)
      updateGame(newGame, row, col)
    } catch (e) {
      console.error(e)
    }
  }, [game, updateGame])

  return { game, loading, newlyRevealedSet, lastClickedCell, startGame, revealCell, flagCell, chordCell }
}
