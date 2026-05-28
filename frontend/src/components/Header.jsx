import { useState, useEffect, useRef } from 'react'
import './Header.css'

export default function Header({ totalMines, flagCount, status, elapsedTime, firstClick, gameId, onReset }) {
  const [displayTime, setDisplayTime] = useState(0)
  const timerRef = useRef(null)
  const startTimeRef = useRef(null)

  useEffect(() => {
    startTimeRef.current = null
    setDisplayTime(0)
    clearInterval(timerRef.current)
  }, [gameId])

  useEffect(() => {
    clearInterval(timerRef.current)

    if (status === 'PLAYING' && !firstClick) {
      if (!startTimeRef.current) {
        startTimeRef.current = Date.now() - (elapsedTime * 1000)
      }
      timerRef.current = setInterval(() => {
        const elapsed = Math.floor((Date.now() - startTimeRef.current) / 1000)
        setDisplayTime(Math.min(elapsed, 999))
      }, 100)
    } else if (status === 'WON' || status === 'LOST') {
      setDisplayTime(Math.min(elapsedTime, 999))
    } else {
      setDisplayTime(0)
    }

    return () => clearInterval(timerRef.current)
  }, [status, firstClick])

  const mineCount = Math.max(-99, totalMines - flagCount)

  const faceEmoji = {
    WON: '😎',
    LOST: '😵',
  }[status] ?? '🙂'

  const fmt = (n, digits = 3) =>
    String(Math.abs(n)).padStart(digits, '0').slice(-digits)

  return (
    <div className="header glass-inner">
      <div className="lcd">
        {mineCount < 0 && <span className="lcd-minus">-</span>}
        <span className="lcd-digits">{fmt(mineCount)}</span>
      </div>

      <button className="face-btn" onClick={onReset} title="New game">
        <span className="face-emoji">{faceEmoji}</span>
      </button>

      <div className="lcd">
        <span className="lcd-digits">{fmt(displayTime)}</span>
      </div>
    </div>
  )
}
