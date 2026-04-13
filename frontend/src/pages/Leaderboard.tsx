import { useEffect, useState } from "react"
import { getRanking, getTopRatedQuests, type PontuacaoContexto, type QuestAvaliadaOutput, type ApiError } from "../api"

const RANK_ICONS = ["👑", "🥈", "🥉"]
const AVALIACAO_MAP: Record<string, number> = {
  ZERO: 0, UM: 1, DOIS: 2, TRES: 3, QUATRO: 4, CINCO: 5,
}

export default function Leaderboard() {
  const [tab, setTab] = useState<"rankings" | "topRated">("rankings")
  const [contexto, setContexto] = useState("")
  const [rankings, setRankings] = useState<PontuacaoContexto[]>([])
  const [topQuests, setTopQuests] = useState<QuestAvaliadaOutput[]>([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState("")

  useEffect(() => {
    if (tab === "topRated" && topQuests.length === 0) {
      setLoading(true)
      getTopRatedQuests(10)
        .then(setTopQuests)
        .catch((e) => setError((e as ApiError).mensagem || "Failed to load"))
        .finally(() => setLoading(false))
    }
  }, [tab])

  const fetchRanking = async () => {
    if (!contexto.trim()) return
    setError("")
    setLoading(true)
    try {
      const data = await getRanking(contexto.trim())
      setRankings(data)
    } catch (e) {
      setError((e as ApiError).mensagem || "Failed to fetch ranking")
      setRankings([])
    }
    setLoading(false)
  }

  return (
    <div>
      <h2 className="font-medieval text-2xl text-ink mb-4">Hall of Champions</h2>

      {/* Tabs */}
      <div className="flex gap-2 mb-6">
        {(["rankings", "topRated"] as const).map((t) => (
          <button
            key={t}
            onClick={() => { setTab(t); setError("") }}
            className={`font-medieval text-sm px-4 py-2 rounded border-2 transition-all cursor-pointer ${
              tab === t
                ? "bg-wood-dark text-gold border-gold"
                : "bg-transparent text-ink-light border-gold/30 hover:border-gold/60"
            }`}
          >
            {t === "rankings" ? "Realm Rankings" : "Most Acclaimed"}
          </button>
        ))}
      </div>

      {error && (
        <p className="text-blood text-sm font-serif bg-blood/10 px-4 py-3 rounded border border-blood/20 mb-4">
          {error}
        </p>
      )}

      {/* Rankings Tab */}
      {tab === "rankings" && (
        <div className="space-y-4">
          <div className="flex gap-3">
            <input
              type="text"
              placeholder="Enter realm name..."
              value={contexto}
              onChange={(e) => setContexto(e.target.value)}
              onKeyDown={(e) => e.key === "Enter" && fetchRanking()}
              className="input-parchment flex-1"
            />
            <button onClick={fetchRanking} disabled={loading || !contexto.trim()} className="btn-wood">
              {loading ? "Loading..." : "View Rankings"}
            </button>
          </div>

          {rankings.length > 0 && (
            <div className="scroll-card">
              <div className="divide-y divide-gold/20">
                {rankings.map((r, i) => (
                  <div key={r.id} className="flex items-center justify-between px-5 py-3">
                    <div className="flex items-center gap-3">
                      <span className="font-medieval text-lg w-8 text-center">
                        {i < 3 ? RANK_ICONS[i] : `${i + 1}.`}
                      </span>
                      <span className="font-serif text-ink">{r.user.username}</span>
                      <span className="text-ink-light/50 text-xs font-serif">
                        Lv. {r.user.nivel}
                      </span>
                    </div>
                    <span className="font-medieval text-gold text-lg">{r.pontos}</span>
                  </div>
                ))}
              </div>
            </div>
          )}

          {!loading && rankings.length === 0 && contexto && !error && (
            <p className="text-center text-ink-light/60 font-manuscript italic py-8">
              No champions have risen in this realm yet.
            </p>
          )}
        </div>
      )}

      {/* Top Rated Tab */}
      {tab === "topRated" && (
        <div className="space-y-3">
          {loading ? (
            <div className="text-center py-12">
              <div className="inline-block w-8 h-8 border-3 border-gold border-t-transparent rounded-full animate-spin" />
            </div>
          ) : topQuests.length === 0 ? (
            <p className="text-center text-ink-light/60 font-manuscript italic py-8">
              No quests have been acclaimed yet.
            </p>
          ) : (
            topQuests.map((q, i) => (
              <div key={`${q.questId}-${i}`} className="scroll-card">
                <div className="px-5 py-4">
                  <p className="font-manuscript text-ink text-lg mb-2">"{q.questDescricao}"</p>
                  <div className="flex items-center justify-between">
                    <span className="text-ink-light text-sm font-serif">
                      Completed by <strong>{q.username}</strong>
                    </span>
                    <div className="flex gap-0.5">
                      {Array.from({ length: 5 }, (_, j) => (
                        <svg key={j} width="16" height="19" viewBox="0 0 32 38" xmlns="http://www.w3.org/2000/svg">
                          <path
                            d="M16 2 L2 10 L2 22 Q2 34 16 36 Q30 34 30 22 L30 10 Z"
                            fill={j < AVALIACAO_MAP[q.avaliacao] ? "#c9a84c" : "transparent"}
                            stroke={j < AVALIACAO_MAP[q.avaliacao] ? "#e8c84c" : "#8b7756"}
                            strokeWidth="2"
                          />
                        </svg>
                      ))}
                    </div>
                  </div>
                </div>
              </div>
            ))
          )}
        </div>
      )}
    </div>
  )
}
