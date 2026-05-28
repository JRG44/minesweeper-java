import './Cell.css'

const NUM_COLORS = ['', '#0A84FF', '#30D158', '#FF453A', '#BF5AF2', '#FF9F0A', '#64D2FF', '#FF375F', '#98989D']

export default function Cell({ cell, size, isNewlyRevealed, revealDelay, gameStatus, onReveal, onFlag, onChord }) {
  const { revealed, flagged, mine, detonated, adjacentMines } = cell
  const isNumber = revealed && !mine && adjacentMines > 0
  const isDone = gameStatus === 'WON' || gameStatus === 'LOST'

  const classNames = ['cell']
  if (detonated)              classNames.push('cell-detonated')
  else if (mine && revealed)  classNames.push('cell-mine')
  else if (revealed)          classNames.push('cell-revealed')
  else if (flagged)           classNames.push('cell-flagged')
  else                        classNames.push('cell-hidden')

  if (isNewlyRevealed)        classNames.push('cell-animate-in')

  const handleClick = () => {
    if (revealed) onChord()
    else onReveal()
  }

  const content = () => {
    if (detonated)                return '💥'
    if (mine && revealed)         return '💣'
    if (flagged && !revealed)     return '🚩'
    if (revealed && isNumber)     return adjacentMines
    return null
  }

  return (
    <div
      className={classNames.join(' ')}
      style={{
        width: size,
        height: size,
        fontSize: size * 0.46,
        animationDelay: isNewlyRevealed ? `${revealDelay}ms` : undefined,
        ...(isNumber ? {
          '--num-color': NUM_COLORS[adjacentMines],
          color: NUM_COLORS[adjacentMines],
          textShadow: `0 0 10px ${NUM_COLORS[adjacentMines]}88, 0 0 20px ${NUM_COLORS[adjacentMines]}44`,
        } : {}),
      }}
      onClick={isDone ? undefined : handleClick}
      onContextMenu={isDone ? undefined : onFlag}
    >
      {content()}
    </div>
  )
}
