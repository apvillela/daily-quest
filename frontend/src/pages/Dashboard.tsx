import { useState } from "react"
import { useAuth } from "../auth-context"
import { getDailyQuest, submitQuest, type DailyQuest, type Avaliacao, type ApiError } from "../api"
import QuestScroll from "../components/QuestScroll"
import RatingStars from "../components/RatingStars"

export default function Dashboard() {
  const { username } = useAuth()
  const [contexto, setContexto] = useState("")
  const [quest, setQuest] = useState<DailyQuest | null>(null)
  const [completada, setCompletada] = useState<boolean | null>(null)
  const [avaliacao, setAvaliacao] = useState<Avaliacao>("TRES")
  const [loading, setLoading] = useState(false)
  const [submitting, setSubmitting] = useState(false)
  const [error, setError] = useState("")
  const [success, setSuccess] = useState("")

  const seekQuest = async () => {
    if (!contexto.trim() || !username) return
    setError("")
    setSuccess("")
    setQuest(null)
    setCompletada(null)
    setLoading(true)
    try {
      const q = await getDailyQuest(username, contexto.trim())
      setQuest(q)
    } catch (e) {
      setError((e as ApiError).mensagem || "Failed to retrieve quest")
    }
    setLoading(false)
  }

  const handleSubmit = async () => {
    if (!quest || completada === null || !username) return
    setSubmitting(true)
    setError("")
    try {
      await submitQuest({
        username,
        questId: quest.id,
        completada,
        avaliacao,
      })
      setSuccess("Thy quest report hath been recorded!")
      setQuest(null)
      setCompletada(null)
    } catch (e) {
      setError((e as ApiError).mensagem || "Failed to submit quest")
    }
    setSubmitting(false)
  }

  return (
    <div className="space-y-8">
      {/* Context Picker */}
      <section>
        <h2 className="font-medieval text-2xl text-ink mb-4">Choose Thy Realm</h2>
        <div className="flex gap-3">
          <input
            type="text"
            placeholder="Enter realm name..."
            value={contexto}
            onChange={(e) => setContexto(e.target.value)}
            onKeyDown={(e) => e.key === "Enter" && seekQuest()}
            className="input-parchment flex-1"
          />
          <button onClick={seekQuest} disabled={loading || !contexto.trim()} className="btn-wood">
            {loading ? "Seeking..." : "Seek Quest"}
          </button>
        </div>
      </section>

      {/* Error / Success */}
      {error && (
        <p className="text-blood text-sm font-serif bg-blood/10 px-4 py-3 rounded border border-blood/20">
          {error}
        </p>
      )}
      {success && (
        <p className="text-emerald text-sm font-serif bg-emerald/10 px-4 py-3 rounded border border-emerald/20">
          {success}
        </p>
      )}

      {/* Quest Display */}
      {quest ? (
        <section className="space-y-6">
          <QuestScroll quest={quest} />

          {/* Submission */}
          <div className="scroll-card">
            <div className="px-6 py-5 space-y-5">
              <h3 className="font-medieval text-lg text-ink">Report Thy Deeds</h3>

              <div className="flex gap-3">
                <button
                  onClick={() => setCompletada(true)}
                  className={`flex-1 py-3 rounded font-medieval text-sm border-2 transition-all cursor-pointer ${
                    completada === true
                      ? "bg-emerald text-parchment-light border-emerald"
                      : "bg-transparent text-emerald border-emerald/40 hover:border-emerald"
                  }`}
                >
                  ✓ Quest Completed
                </button>
                <button
                  onClick={() => setCompletada(false)}
                  className={`flex-1 py-3 rounded font-medieval text-sm border-2 transition-all cursor-pointer ${
                    completada === false
                      ? "bg-blood text-parchment-light border-blood"
                      : "bg-transparent text-blood border-blood/40 hover:border-blood"
                  }`}
                >
                  ✗ Quest Failed
                </button>
              </div>

              <div>
                <p className="text-ink-light text-sm mb-2 font-serif">Rate this quest:</p>
                <RatingStars value={avaliacao} onChange={setAvaliacao} />
              </div>

              <button
                onClick={handleSubmit}
                disabled={completada === null || submitting}
                className="btn-wood w-full"
              >
                {submitting ? "Submitting..." : "Submit Thy Report"}
              </button>
            </div>
          </div>
        </section>
      ) : (
        !loading &&
        !success && (
          <div className="text-center py-12">
            <p className="font-manuscript text-ink-light/60 text-lg italic">
              No quest hath been assigned. Choose a realm and seek thy destiny.
            </p>
          </div>
        )
      )}
    </div>
  )
}
