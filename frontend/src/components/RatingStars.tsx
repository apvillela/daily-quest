import type { Avaliacao } from "../api"

const RATINGS: Avaliacao[] = ["UM", "DOIS", "TRES", "QUATRO", "CINCO"]
const LABELS = ["I", "II", "III", "IV", "V"]

function Shield({ filled, onClick, label }: { filled: boolean; onClick: () => void; label: string }) {
  return (
    <button
      type="button"
      onClick={onClick}
      className="transition-transform hover:scale-110 cursor-pointer"
      title={label}
    >
      <svg width="32" height="38" viewBox="0 0 32 38" xmlns="http://www.w3.org/2000/svg">
        <path
          d="M16 2 L2 10 L2 22 Q2 34 16 36 Q30 34 30 22 L30 10 Z"
          fill={filled ? "#c9a84c" : "transparent"}
          stroke={filled ? "#e8c84c" : "#8b7756"}
          strokeWidth="2"
        />
        {filled && (
          <text
            x="16"
            y="22"
            textAnchor="middle"
            dominantBaseline="middle"
            fill="#3a2218"
            fontSize="10"
            fontFamily="MedievalSharp"
          >
            {label}
          </text>
        )}
      </svg>
    </button>
  )
}

export default function RatingStars({
  value,
  onChange,
}: {
  value: Avaliacao
  onChange: (v: Avaliacao) => void
}) {
  const activeIndex = RATINGS.indexOf(value)

  return (
    <div className="flex gap-1 items-center">
      {RATINGS.map((rating, i) => (
        <Shield
          key={rating}
          filled={i <= activeIndex}
          onClick={() => onChange(rating)}
          label={LABELS[i]}
        />
      ))}
    </div>
  )
}
