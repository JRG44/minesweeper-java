import './DifficultySelector.css'

const DIFFICULTIES = [
  { key: 'BEGINNER', label: 'Beginner', sub: '9×9 · 10 mines' },
  { key: 'INTERMEDIATE', label: 'Intermediate', sub: '16×16 · 40 mines' },
  { key: 'EXPERT', label: 'Expert', sub: '30×16 · 99 mines' },
]

export default function DifficultySelector({ onSelect, current, disabled }) {
  return (
    <div className="difficulty-selector">
      {DIFFICULTIES.map(d => (
        <button
          key={d.key}
          className={`diff-btn glass ${current === d.key ? 'active' : ''}`}
          onClick={() => onSelect(d.key)}
          disabled={disabled}
        >
          <span className="diff-label">{d.label}</span>
          <span className="diff-sub">{d.sub}</span>
        </button>
      ))}
    </div>
  )
}
