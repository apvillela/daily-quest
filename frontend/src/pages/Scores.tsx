import { useEffect, useState } from "react"
import { useAuth } from "../auth-context"
import { getAllUserScores, type PontuacaoContexto, type ApiError } from "../api"

export default function Scores() {
  const { username } = useAuth()
  const [scores, setScores] = useState<PontuacaoContexto[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState("")

  const fetchScores = async () => {
    if (!username) return
    setLoading(true)
    setError("")
    try {
      const data = await getAllUserScores(username)
      setScores(data)
    } catch (e) {
      setError((e as ApiError).mensagem || "Failed to fetch scores")
    }
    setLoading(false)
  }

  useEffect(() => {
    fetchScores()
  }, [username])

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h2 className="font-medieval text-2xl text-ink">Thy Coffers</h2>
        <button onClick={fetchScores} disabled={loading} className="btn-wood text-sm px-4 py-2">
          Refresh
        </button>
      </div>

      {error && (
        <p className="text-blood text-sm font-serif bg-blood/10 px-4 py-3 rounded border border-blood/20 mb-4">
          {error}
        </p>
      )}

      {loading ? (
        <div className="text-center py-12">
          <div className="inline-block w-8 h-8 border-3 border-gold border-t-transparent rounded-full animate-spin" />
        </div>
      ) : scores.length === 0 ? (
        <div className="text-center py-12">
          <p className="font-manuscript text-ink-light/60 text-lg italic">
            Thy coffers are empty. Complete quests to earn gold!
          </p>
        </div>
      ) : (
        <div className="grid gap-4 sm:grid-cols-2">
          {scores.map((s) => (
            <div key={s.id} className="scroll-card">
              <div className="px-5 py-4">
                <p className="font-medieval text-ink text-lg mb-1">{s.contexto.nome}</p>
                <div className="flex items-baseline gap-2">
                  <span className="text-gold text-3xl font-medieval">{s.pontos}</span>
                  <span className="text-ink-light/60 text-sm font-serif">gold</span>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  )
}
