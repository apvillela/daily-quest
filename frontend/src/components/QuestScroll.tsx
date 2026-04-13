import type { DailyQuest } from "../api"

const NIVEL_CONFIG = {
  FACIL: { label: "Fácil", color: "bg-emerald", points: 100 },
  MEDIO: { label: "Médio", color: "bg-royal", points: 200 },
  DIFICIL: { label: "Difícil", color: "bg-blood", points: 300 },
}

export default function QuestScroll({ quest }: { quest: DailyQuest }) {
  const nivel = NIVEL_CONFIG[quest.nivel]

  return (
    <div className="scroll-card">
      <div className="px-6 py-5">
        <p className="font-manuscript text-xl leading-relaxed text-ink mb-4">
          "{quest.descricao}"
        </p>

        <div className="flex flex-wrap gap-3 items-center">
          <span
            className={`${nivel.color} text-parchment-light text-sm font-medieval px-3 py-1 rounded`}
          >
            {nivel.label} — {nivel.points} pts
          </span>

          <span className="text-ink-light text-sm font-serif">
            Realm: <strong>{quest.contexto.nome}</strong>
          </span>

          {quest.isExclusiva && (
            <span className="text-gold text-sm font-medieval italic">
              ✦ Legendary Quest
            </span>
          )}
        </div>
      </div>
    </div>
  )
}
